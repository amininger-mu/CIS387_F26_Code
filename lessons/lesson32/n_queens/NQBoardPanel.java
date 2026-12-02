/*************************************************
 * Implements a panel that draws an NxN chessboard
 *   and the NQueens solution
 *************************************************/

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class NQBoardPanel extends JPanel {
    private final static int WIDTH = 800;

    private final int N;
    private NQState solution;

	public NQBoardPanel(int N, NQState solution) {
        this.N = N;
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

        Color[] colors = { Color.white, Color.black };
		
        int sqSize = WIDTH / N;
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < N; c++) {
                int color = (r+c) % 2;
                g2.setColor(colors[color]);
                g2.fillRect(c*sqSize, r*sqSize, sqSize, sqSize);

                if (solution != null && solution.queens[r] == c) {
                    g2.setColor(Color.red);
                    g2.fillOval(c*sqSize+5, r*sqSize+5, sqSize-10, sqSize-10);
                }
			}
		}
	}
}
