/**********************************************************
 * Defines the search space for the N-Queens Puzzle
 * 
 * Given a NxN chessboard, place N queen so that
 *   no two queens are attacking each other
 * 
 * This contains methods for implementing the search space
 * -- initialState() -> s
 * -- isSolution(s) -> boolean
 * -- getActions(s) -> { a }
 * -- applyAction(s, a) -> s'
 **********************************************************/
import java.util.ArrayList;
import java.util.Arrays;

public class NQStateSpace {
    private final int N;

    // Defines the search space of the given size N
    public NQStateSpace(int N) {
        this.N = N;
    }

    // Returns the initial state (no queens on board)
    public NQState initialState() {
        return new NQState(N);
    }

    // Returns true if all columns are filled (next column = N)
    public boolean isSolution(NQState state) {
        return state.row == N;
    }

    // Returns a list of valid actions in the given state
    // - checks which spots in the current row are still valid
    public Iterable<Integer> getActions(NQState state) {

        // Track which of the squares are still valid
        boolean[] isValid = new boolean[N];
        Arrays.fill(isValid, true);

        // Check each previous queen 
        for (int qr = 0; qr < state.row; qr++) {
            // Mark queen's row as invalid
            int qc = state.queens[qr];
            isValid[qc] = false;

            // Mark diagonals as invalid
            int dr = state.row - qr;
            if (qc - dr >= 0)
                isValid[qc - dr] = false;
            if (qc + dr < N)
                isValid[qc + dr] = false;
        }

        // Compile the list of valid actions
        var actions = new ArrayList<Integer>();
        for (int col = 0; col < N; col++) {
            if (isValid[col]) {
                actions.add(col);
            }
        }

        return actions;
    }

    // Returns the state after applying the given action
    //   (Adding a queen at the indicated row/col)
    public NQState applyAction(NQState state, int col) {
        int[] queens = state.queens.clone();
        queens[state.row] = col;
        return new NQState(queens, state.row + 1);
    }
}
