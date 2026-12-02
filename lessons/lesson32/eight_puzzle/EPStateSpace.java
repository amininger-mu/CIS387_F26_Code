import java.util.ArrayList;
import java.util.Random;

public class EPStateSpace implements BestFirstSearch.GraphGenerator<EPState> {
    enum Action {
        NORTH, EAST, SOUTH, WEST;

        public final static int[][] DIRECTIONS = { {-1, 0}, {0, 1}, {1, 0}, {0, -1} };
        public static int[] getDir(Action a) {
            return DIRECTIONS[a.ordinal()];
        }
    }

    public final int N;
    public EPStateSpace(int N) {
        this.N = N;
    }

    public EPState initialState() {
        // Shuffle 1000 times
        EPState state = goalState();
        Random rng = new Random(42L);
        for (int i = 0; i < 1000; i++) {
            ArrayList<Action> actions = actions(state);
            int randChoice = rng.nextInt(actions.size());
            state = result(state, actions.get(randChoice));
        }
        return state;
    }

    public EPState goalState() {
        int[][] solved = new int[N][N];
        int i = 0;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++, i++) {
                solved[r][c] = i;
            }
        }
        return new EPState(solved);
    }

    public ArrayList<Action> actions(EPState state) {
        ArrayList<Action> validActions = new ArrayList<>();
        for (Action a : Action.values()) {
            int[] dir = Action.getDir(a);
            int newZR = state.zeroRow + dir[0];
            int newZC = state.zeroCol + dir[1];
            if (newZR >= 0 && newZR < N && newZC >= 0 && newZC < N) {
                validActions.add(a);
            }
        }
        return validActions;
    }

    public EPState result(EPState state, Action action) {
        int[] dir = Action.getDir(action);

        int newZR = state.zeroRow + dir[0];
        int newZC = state.zeroCol + dir[1];

        int[][] newGrid = new int[N][N];
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                newGrid[r][c] = state.grid[r][c];
            }
        }
        newGrid[state.zeroRow][state.zeroCol] = state.grid[newZR][newZC];
        newGrid[newZR][newZC] = 0;

        return new EPState(newGrid);
    }
    
    public Iterable<DirectedEdge<EPState>> adj(EPState state) {
        ArrayList<DirectedEdge<EPState>> edges = new ArrayList<>();
        for (Action a : actions(state)) {
            EPState s2 = result(state, a);
            edges.add(new DirectedEdge<>(state, s2, 1));
        }
        return edges;
    }
}
