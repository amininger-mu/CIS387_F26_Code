import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class BestFirstSearch {

	// Associate each vertex with a cost in the priority queue
	private static record SearchNode(int v, double g, double f) {
		public static int compare(SearchNode node1, SearchNode node2) {
			return Double.compare(node1.f, node2.f);
		}
	}

	// functional interface Evaluation<State>
	// eval(int, double) -> double
	//   compute the evaluation function f(v) 
	//   for a given vertex + current path cost g(v)
	@FunctionalInterface 
	public interface Evaluation {
		double eval(int v, double g);
	}

	private Iterable<DirectedEdge> path = null;
	private int iters = 0;

	public BestFirstSearch(EdgeWeightedDigraph G, int start, int goal, Evaluation f) {
		var distTo = new double[G.V()];
		var edgeTo = new DirectedEdge[G.V()];
		Arrays.fill(distTo, Double.POSITIVE_INFINITY);

		var frontier  = new PriorityQueue<SearchNode>(SearchNode::compare);

		distTo[start] = 0;
		frontier.add(new SearchNode(start, 0, f.eval(start, 0)));

		while (!frontier.isEmpty()) {
			iters++;
			SearchNode n = frontier.poll();

			// If we found the goal, construct the path
			if (n.v == goal) {
				path = constructPath(edgeTo, start, goal);
				return;
			}

			if (n.g > distTo[n.v]) continue;

			for (DirectedEdge e : G.adj(n.v)) {
				int w = e.to();
				
				double newDist = distTo[n.v] + e.weight();
				if (newDist < distTo[w]) {
					distTo[w] = newDist;
					edgeTo[w] = e;
					frontier.add(new SearchNode(w, newDist, f.eval(w, newDist)));
				}
			}
		}
	}

	// Returns true if there is a path from start to goal
	public boolean hasPath() {
		return path != null;
	}

	// Returns an interable set of edges on the shortest path to v to goal
	public Iterable<DirectedEdge> path() {
		return path;
	}

	private Iterable<DirectedEdge> constructPath(DirectedEdge[] edgeTo, int start, int goal) {
		var path = new LinkedList<DirectedEdge>();
		int v = goal;
		while (edgeTo[v] != null) {
			var e = edgeTo[v];
			path.addFirst(e);
			v = e.from();
		}
		return path;
	}

	public int iters() {
		return iters;
	}

	public static void main(String[] args) {
		// Runs a little test program, following example from class
		EdgeWeightedDigraph  G = new EdgeWeightedDigraph(8);
		G.addEdge(new DirectedEdge(0, 2, 0.26));
		G.addEdge(new DirectedEdge(0, 4, 0.38));
		G.addEdge(new DirectedEdge(2, 7, 0.34));
		G.addEdge(new DirectedEdge(4, 5, 0.35));
		G.addEdge(new DirectedEdge(7, 3, 0.39));
		G.addEdge(new DirectedEdge(5, 1, 0.32));
		G.addEdge(new DirectedEdge(3, 6, 0.52));
		G.addEdge(new DirectedEdge(4, 7, 0.37));
		G.addEdge(new DirectedEdge(7, 5, 0.28));
		G.addEdge(new DirectedEdge(5, 4, 0.35));
		G.addEdge(new DirectedEdge(5, 7, 0.28));
		G.addEdge(new DirectedEdge(1, 3, 0.29));
		G.addEdge(new DirectedEdge(6, 2, 0.40));
		G.addEdge(new DirectedEdge(6, 0, 0.58));
		G.addEdge(new DirectedEdge(6, 4, 0.93));

		var UCS = new BestFirstSearch(G, 0, 6, (v, d) -> d);
		if (UCS.hasPath()) {
			double total = 0;
			for (var e : UCS.path()) {
				System.out.println(e);
				total += e.weight();
			}
			System.out.println("Total Cost: " + total);
		} else {
			System.out.println("No path found");
		}
	}
}
