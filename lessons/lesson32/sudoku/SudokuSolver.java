import java.awt.BorderLayout;
import java.awt.Font;
import java.io.File;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class SudokuSolver extends JFrame {
	protected JLabel header;

	protected SudokuBoardPanel boardPanel;

	protected SudokuStateSpace stateSpace;
	private int iters = 0;

	/** Basic Simulator - must give the desired FPS to run at **/
	public SudokuSolver(Sudoku sudoku) {

		// Search for Solution
		stateSpace = new SudokuStateSpace();
		long start = System.currentTimeMillis();

		// --------------------------------------------- //
		// Version 1: Create copies of states

		var solution = findSolution(sudoku);

		// --------------------------------------------- //
		// Version 2: Modify the original state (no copying)

		// Sudoku solution = null;
		// if (findSolutionWithUndo(sudoku)) {
		// 	  solution = sudoku;
		// }

		// --------------------------------------------- //

		long elapsed = System.currentTimeMillis() - start;
		if (solution == null) {
			createHeader("No Solution Found");
			boardPanel = new SudokuBoardPanel(sudoku);
		} else {
			createHeader("# States: " + iters + ", Time: " + elapsed + "ms");
			boardPanel = new SudokuBoardPanel(solution);
		}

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
    Sudoku findSolution(Sudoku sudoku) {
        iters++;
        if (stateSpace.isSolution(sudoku)) {
            return sudoku;
        }
		
		int row = sudoku.nextPos / 9;
		int col = sudoku.nextPos % 9;

		// If there already is a digit there, skip over it
		if (sudoku.grid[row][col] != 0) {
			Sudoku newSudoku = sudoku.clone();
			newSudoku.nextPos++;
			return findSolution(newSudoku);
		}

        for (var digit : stateSpace.getValidDigits(sudoku)) {
			Sudoku newSudoku = stateSpace.markDigitOnCopy(sudoku, digit);

            Sudoku solution = findSolution(newSudoku);
            if (solution != null) {
                return solution;
            }
        }

        return null;
    }

	/*** Implements recursive backtracking search + undo ****/
    boolean findSolutionWithUndo(Sudoku sudoku) {
        iters++;
        if (stateSpace.isSolution(sudoku)) {
            return true;
        }

		// If there already is a digit there, skip over it
		int row = sudoku.nextPos / 9;
		int col = sudoku.nextPos % 9;
		if (sudoku.grid[row][col] != 0) {
			sudoku.nextPos++;
			boolean result = findSolutionWithUndo(sudoku);
			sudoku.nextPos--;
			return result;
		}

        for (var digit : stateSpace.getValidDigits(sudoku)) {
			stateSpace.markDigit(sudoku, digit);

			if (findSolutionWithUndo(sudoku)) {
				return true;
			}

			stateSpace.undoDigit(sudoku);
        }

        return false;
    }
	
	public static void main(String[] args) throws IOException {
		Sudoku sudoku = new Sudoku();
		if (args.length > 0) {
			File file = new File(args[0]);
			sudoku = new Sudoku(file);
		}

		var solver = new SudokuSolver(sudoku);
	}
}
