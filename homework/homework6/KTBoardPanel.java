/*************************************************
 * Implements a panel that draws an NxN chessboard
 *   and the Knight's Tour solution
 *************************************************/

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import javax.swing.JPanel;

public class KTBoardPanel extends JPanel {
    private final static int WIDTH = 800;

    private final int N;
    private ArrayList<Square> solution;

	public KTBoardPanel(int N, ArrayList<Square> solution) {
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
		int half = sqSize/2;

		// Draw the black and white checkerboard
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < N; c++) {
                int color = (r+c) % 2;
                g2.setColor(colors[color]);
                g2.fillRect(c*sqSize, r*sqSize, sqSize, sqSize);
			}
		}

		// Draw the solution path

		g2.setColor(Color.blue);
		g2.setStroke(new BasicStroke(4));
		for (int i = 0; i < solution.size()-1; i++) {
			Square sq1 = solution.get(i);
			Square sq2 = solution.get(i+1);

			// Draw Line between two squares
			g2.drawLine(sq1.col()*sqSize + half, sq1.row()*sqSize + half, 
		    	        sq2.col()*sqSize + half, sq2.row()*sqSize + half);

			// Draw a circle in the center of square 2
			g2.fillOval(sq2.col()*sqSize+half-10, sq2.row()*sqSize+half-10, 20, 20);
		}
	}
}
