
public class MisplacedTileHeuristic {
	
	/** Returns the number of tiles in s that are not in the correct position
	 *  (Does NOT count the empty tile) **/
	public static int h(EPState s) {
		int total = 0;
		for (int i = 0; i < 9; i++) {
			int tile = s.grid[i/3][i%3];
			if (tile != 0 && tile != i) {
				total++;
			}
		}
		return total;
	}
}
