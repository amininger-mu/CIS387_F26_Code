/***********************************************************
 * class KnightsTourSolver
 *
 * run program: java KnightsTourSolver <N>
 * 
 * Solves the knight's tour puzzle on an NxN chessboard
 *   using recursive backtracking search
 *   and draws the solution
 *
 **********************************************************/
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.LinkedList;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class KnightsTourSolver extends JFrame {
	protected JLabel header;

	protected KTBoardPanel boardPanel;

	protected KTStateSpace stateSpace;
	private int iters = 0;

	/** Basic Simulator - must give the desired FPS to run at **/
	public KnightsTourSolver(int N) {

		// Search for Solution
		stateSpace = new KTStateSpace(N);
		long start = System.currentTimeMillis();

		KTState state = stateSpace.initialState();

		if(findSolution(state)) {
			long elapsed = System.currentTimeMillis() - start;
			createHeader("# States: " + iters + ", Time: " + elapsed + "ms");
		} else {
			createHeader("No Solution Found");
		}

        // TODO: extract your solution as a list of squares and set them here
        ArrayList<Square> solutionPath; 

		boardPanel = new KTBoardPanel(N, solutionPath);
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

	/*** Implements recursive backtracking search to find the knight's tour solution
	 *		(Should modify the state in-place, no copies)
	 ***/
    boolean findSolution(KTState state) {

    }

	public static void main(String[] args) {
		int N = 5;
		if (args.length > 0) {
			N = Integer.parseInt(args[0]);
		}

		var solver = new KnightsTourSolver(N);
	}
}
