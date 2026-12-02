/*************************************************
 * Implements a panel that draws an NxN chessboard
 *   and the NQueens solution
 *************************************************/

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Stroke;

import javax.swing.JPanel;

public class SudokuBoardPanel extends JPanel {
    private final static int WIDTH = 600;

    private Sudoku solution;

	public SudokuBoardPanel(Sudoku solution) {
        this.solution = solution;
	}

	@Override
	public Dimension getPreferredSize() {
		return new Dimension(WIDTH, WIDTH);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;

		int sqSize = WIDTH / 9;
		g2.setFont(new Font("Source Sans 3", Font.PLAIN, 42));

		for (int r = 0; r < 9; r++) {
			for (int c = 0; c < 9; c++) {
                g2.setColor(Color.black);
                g2.drawRect(c*sqSize, r*sqSize, sqSize, sqSize);

				int digit = solution.grid[r][c];
				g2.drawString(Integer.toString(digit), c*sqSize + 20, (r+1)*sqSize - 20);
			}
		}

		g2.setStroke(new BasicStroke(4));
		g2.drawLine(3*sqSize, 0, 3*sqSize, 9*sqSize);
		g2.drawLine(6*sqSize, 0, 6*sqSize, 9*sqSize);
		g2.drawLine(0, 3*sqSize, 9*sqSize, 3*sqSize);
		g2.drawLine(0, 6*sqSize, 9*sqSize, 6*sqSize);
	}
}
