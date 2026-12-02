import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class NQueensSolver extends JFrame {
    protected JLabel header;

    protected NQBoardPanel boardPanel;

    protected NQStateSpace stateSpace;
    private int iters = 0;

    /** Basic Simulator - must give the desired FPS to run at **/
    public NQueensSolver(int N) {

        // Search for Solution
        stateSpace = new NQStateSpace(N);
        long start = System.currentTimeMillis();

        // --------------------------------------------- //
        // Version 1: Create copies of states

        var solution = findSolution(stateSpace.initialState());

        // --------------------------------------------- //
        // Version 2: Modify the original state (no copying)

        // NQState state = stateSpace.initialState();
        // NQState solution = null;
        // if (findSolutionWithUndo(state)) {
        //     solution = state;
        // }

        // --------------------------------------------- //

        long elapsed = System.currentTimeMillis() - start;
        if (solution == null) {
            createHeader("No Solution Found");
        } else {
            createHeader("# States: " + iters + ", Time: " + elapsed + "ms");
        }

        boardPanel = new NQBoardPanel(N, solution);
        this.add(boardPanel);

        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /** Creates the top header **/
    protected void createHeader(String text) {
        var uiFont = new Font("Source Sans 3", Font.BOLD, 24);

        header = new JLabel(text);
        header.setFont(uiFont);
        this.add(header, BorderLayout.PAGE_START);
    }

    /*** Implements recursive backtracking search + state cloning ****/
    NQState findSolution(NQState state) {
        iters++;
        if (stateSpace.isSolution(state)) {
            return state;
        }

        for (var col : stateSpace.getActions(state)) {
            NQState newState = state.clone();
            newState.queens[state.row] = col;
            newState.row++;

            NQState solution = findSolution(newState);
            if (solution != null) {
                return solution;
            }
        }

        return null;
    }

    /*** Implements recursive backtracking search + undo ****/
    boolean findSolutionWithUndo(NQState state) {
        iters++;
        if (stateSpace.isSolution(state)) {
            return true;
        }

        for (var col : stateSpace.getActions(state)) {
            // Apply action directly to state
            state.queens[state.row] = col;
            state.row++;

            if (findSolutionWithUndo(state)) {
                return true;
            }

            // Undo action
            state.row--;
            state.queens[state.row] = 0;
        }

        return false;
    }
    
    public static void main(String[] args) {
        int N = 8;
        if (args.length > 0) {
            N = Integer.parseInt(args[0]);
        }

        var nqueens = new NQueensSolver(N);
    }
}
