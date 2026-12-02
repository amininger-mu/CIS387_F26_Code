import java.lang.constant.DirectMethodHandleDesc;
import java.security.spec.EdECPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.function.Function;

public class BestFirstSearch<S> {

	// Associate each state with a cost in the priority queue
	private record SearchNode<S>(S s, double g, double f) {
		public static <T> int compare(SearchNode<T> node1, SearchNode<T> node2) {
			return Double.compare(node1.f, node2.f);
		}
	}

	// functional interface Evaluation
	// eval(int, double) -> double
	//   compute the evaluation function f(v) 
	//   for a given vertex + current path cost (dist)
	@FunctionalInterface 
	public static interface Evaluation<S> {
		double eval(S s, double dist);
	}

	@FunctionalInterface 
	public static interface GraphGenerator<S> {
		Iterable<DirectedEdge<S>> adj(S s);
	}

	private Iterable<DirectedEdge<S>> path = null;
	
	private int iters = 0;

	public BestFirstSearch(GraphGenerator<S> G, S start, S goal, Evaluation<S> f) {
		var distTo = new HashMap<S, Double>();
		var edgeTo = new HashMap<S, DirectedEdge<S>>();

		var frontier  = new PriorityQueue<SearchNode<S>>(SearchNode::compare);

		distTo.put(start, 0.0);
		frontier.add(new SearchNode<S>(start, 0, f.eval(start, 0)));

		while (!frontier.isEmpty()) {
			iters++;
			SearchNode<S> n = frontier.poll();
			S v = n.s;

			// If we found the goal, construct the path
			if (v.equals(goal)) {
				path = constructPath(edgeTo, start, goal);
				return;
			}

			if (n.g > distTo.get(n.s)) continue;

			for (DirectedEdge<S> e : G.adj(v)) {
				S w = e.to();
				
				double newDist = distTo.get(v) + e.weight();
				if (newDist < distTo.getOrDefault(w, Double.POSITIVE_INFINITY)) {
					distTo.put(w, newDist);
					edgeTo.put(w, e);
					frontier.add(new SearchNode<S>(w, newDist, f.eval(w, newDist)));
				}
			}
		}
	}

	// Returns true if there is a path from start to goal
	public boolean hasPath() {
		return path != null;
	}

	// Returns an interable set of edges on the shortest path to v to goal
	public Iterable<DirectedEdge<S>> path() {
		return path;
	}

	public int iters() {
		return iters;
	}

	private Iterable<DirectedEdge<S>> constructPath(HashMap<S, DirectedEdge<S>> edgeTo, S start, S goal) {
		var path = new LinkedList<DirectedEdge<S>>();
		S v = goal;
		while (edgeTo.containsKey(v)) {
			var e = edgeTo.get(v);
			path.addFirst(e);
			v = e.from();
		}
		return path;
	}

}
