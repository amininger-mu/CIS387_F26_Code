import de.topobyte.osm4j.core.access.OsmIterator;
import de.topobyte.osm4j.core.model.iface.*;
import de.topobyte.osm4j.core.model.util.OsmModelUtil;
import de.topobyte.osm4j.pbf.seq.PbfIterator;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.security.spec.EdECPoint;
import java.io.File;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Navigator {
    // A Map from OSM ID -> OsmNode
    private HashMap<Long, OsmNode> nodeMap;

    // A Map from OSM ID -> vertex id
    private HashMap<Long, Integer> vertexMap;

    // A lookup table for vertex id -> OsmNode
    private ArrayList<OsmNode> vertexNodes;

    // A list of all the 'OsmWays' in the dataset
    private ArrayList<OsmWay> ways;

    // The extracted weighted-edge digraph structure
    private EdgeWeightedDigraph G;

    public Navigator(File mapFile) throws Exception {
        nodeMap = new HashMap<Long, OsmNode>();
        vertexMap = new HashMap<Long, Integer>();
        vertexNodes = new ArrayList<OsmNode>();
        ways = new ArrayList<OsmWay>();

        // Step 1: Read the data and get the nodes/ways
        try (FileInputStream in = new FileInputStream(mapFile)) {
            for (EntityContainer c : new PbfIterator(in, false)) {
                if (c.getType() == EntityType.Node) {
                    OsmNode osmNode = (OsmNode) c.getEntity();
                    nodeMap.put(osmNode.getId(), osmNode);
                } else if (c.getType() == EntityType.Way) {
                    ways.add((OsmWay)c.getEntity());
                }
            }
        }

        G = constructGraph();
    }

    // Returns the created edge-weighted digraph with the map data
    public EdgeWeightedDigraph digraph() {
        return G;
    }

    // Returns the vertex index for the given node
    public int vertexOf(OsmNode node) {
        return vertexMap.get(node.getId());
    }

    // Returns the node associated with a given vertex
    public OsmNode nodeOf(int vertex) {
        return vertexNodes.get(vertex);
    }

    private EdgeWeightedDigraph constructGraph() {
        EdgeWeightedDigraph G = new EdgeWeightedDigraph(nodeMap.size());

        for (OsmNode node : nodeMap.values()) {
            vertexMap.put(node.getId(), vertexNodes.size());
            vertexNodes.add(node);
        }

        for (OsmWay way : ways) {
            addWay(G, way);
        }

        return G;
    }


    private void addWay(EdgeWeightedDigraph G, OsmWay way) {
        Map<String, String> tags = OsmModelUtil.getTagsAsMap(way);

        if (!tags.containsKey("highway")) return;

        for (int i = 0; i < way.getNumberOfNodes()-1; i++) {
            OsmNode n1 = nodeMap.get(way.getNodeId(i));
            OsmNode n2 = nodeMap.get(way.getNodeId(i+1));
            double dist = distance(n1, n2);

            int v1 = vertexMap.get(n1.getId());
            int v2 = vertexMap.get(n2.getId());
            
            G.addEdge(new DirectedEdge(v1, v2, dist));
            if (tags.getOrDefault("oneway", "no").equals("no")) {
                G.addEdge(new DirectedEdge(v2, v1, dist));
            }
        }
    }

    /**************************** GET CLOSEST **********************************
     * Given a latitude and longitude,
     * Find the closest node that is on the road network 
     **************************************************************************/
    private OsmNode getClosest(double lat, double lon) {
        double cosLat = Math.cos(Math.toRadians(lat));
        OsmNode closest = null;
        double closestDist = Double.MAX_VALUE;
        for (OsmNode node : nodeMap.values()) {
            int v = vertexMap.get(node.getId());
            var edges = G.adj(v);
            if (!edges.iterator().hasNext()) continue; // If no outgoing edges, don't consider it

            double dist = distance(node.getLatitude(), node.getLongitude(), lat, lon);
            if (dist < closestDist) {
                closest = node;
                closestDist = dist;
            }
        }
        return closest;
    }


    /************************* DISTANCE CALCULATION ****************************
     * These two methods help get the distance between two nodes
     * by using the haversine calculation to get distance on a sphere (earth)
     **************************************************************************/

    private static final double EARTH_RADIUS_M = 6_371_008.8; // mean Earth radius

    /** Great-circle distance in meters between two OSM nodes. */
    public static double distance(OsmNode a, OsmNode b) {
        return distance(a.getLatitude(), a.getLongitude(), b.getLatitude(), b.getLongitude());
    }

    /** Great-circle distance in meters between two lat/lon points (degrees). */
    public static double distance(double lat1, double lon1, double lat2, double lon2) {
        double phi1 = Math.toRadians(lat1);
        double phi2 = Math.toRadians(lat2);
        double dPhi = Math.toRadians(lat2 - lat1);
        double dLambda = Math.toRadians(lon2 - lon1);

        double h = Math.sin(dPhi / 2) * Math.sin(dPhi / 2)
                 + Math.cos(phi1) * Math.cos(phi2)
                 * Math.sin(dLambda / 2) * Math.sin(dLambda / 2);

        return 2 * EARTH_RADIUS_M * Math.asin(Math.min(1.0, Math.sqrt(h)));
    }

    /************************* PATH TO GEO JSON ****************************
     * Given a path found during the search,
     * converts it into a json String representation
     * that can be visualized at https://geojson.io
     **************************************************************************/

    public String pathToGeoJson(Iterable<DirectedEdge> path) {

        StringBuilder sb = new StringBuilder("{\"type\":\"Feature\",\"properties\":{}," + 
            "\"geometry\":{\"type\":\"LineString\",\"coordinates\":[");

        boolean first = true;
        for (var edge : path) {
            OsmNode n1 = vertexNodes.get(edge.from());
            OsmNode n2 = vertexNodes.get(edge.to());
            if (first) {
                // Need to specify [lon,lat]
                sb.append(String.format("[%.6f, %.6f]", n1.getLongitude(), n1.getLatitude()));
                first=false;
            }
            sb.append(String.format(",[%.6f,%.6f]", n2.getLongitude(), n2.getLatitude()));
        }
        return sb.append("]}}").toString();
    }


    public void summarizeSearch(BestFirstSearch search, File jsonFile) {
        if (!search.hasPath()) {
            System.out.println("No Path Found");
        } else {
            Iterable<DirectedEdge> path = search.path();
            double total = 0;
            for (var e : path) total += e.weight();

            // Print the total path length in meters
            System.out.printf("Path Found, Length = %.1f meters\n", total);
            System.out.println("Explored " + search.iters() + " vertices");
            System.out.println();

            try (PrintWriter writer = new PrintWriter(jsonFile)) {
                writer.write(pathToGeoJson(path));
            } catch (Exception e) { } 
        }
    }

    public static void main(String[] args) throws Exception{
        File file = new File(args[0]);
        Navigator nav = new Navigator(file);

        OsmNode start = nav.getClosest(40.231160, -76.965265); // Home
        // OsmNode start = nav.getClosest(40.178833, -76.989190); // Chik-fil-a
        OsmNode goal = nav.getClosest(40.157273,-76.990572); // Messiah

        int startV = nav.vertexOf(start);
        int endV = nav.vertexOf(goal);

        /*********** Uniform Cost Search ***********/
        System.out.println("UCS");
        BestFirstSearch.Evaluation ucsEval = (v, g) -> g;
        var ucsSearch = new BestFirstSearch(nav.digraph(), startV, endV, ucsEval);
        nav.summarizeSearch(ucsSearch, new File("ucs.json"));

        /*********** Greedy Best-First Search ***********/
        System.out.println("Greedy");
        BestFirstSearch.Evaluation greedyEval = (v, g) -> distance(nav.nodeOf(v), goal);
        var greedySearch = new BestFirstSearch(nav.digraph(), startV, endV, greedyEval);
        nav.summarizeSearch(greedySearch, new File("greedy.json"));

        /**************** A* Search ****************/
        System.out.println("A*");
        BestFirstSearch.Evaluation astarEval = (v, g) -> g + distance(nav.nodeOf(v), goal);
        var astarSearch = new BestFirstSearch(nav.digraph(), startV, endV, astarEval);
        nav.summarizeSearch(astarSearch, new File("astar.json"));
    }
}
