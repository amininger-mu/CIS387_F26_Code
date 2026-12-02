import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class EightPuzzlePanel extends JPanel {

	protected int WIDTH = 800;
	protected int N;
	
	protected EPState curState;

	public EightPuzzlePanel(EPState initialState) {
		curState = initialState;
		N = curState.grid.length;
	}

	public void setState(EPState state) {
		curState = state;
	}

	@Override
	public Dimension getPreferredSize() {
		return new Dimension(WIDTH, WIDTH);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		
		g2.setStroke(new BasicStroke(3));
		g2.setFont(new Font("Source Sans 3", Font.BOLD, 40));
		
		// Draw the NxN squares
		int SQUARE_SIZE = WIDTH / N;
		int offset = SQUARE_SIZE/2;
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < N; c++) {
				Integer val = curState.grid[r][c];
				if (val == 0) {
					// Draw empty space
					g2.setColor(Color.white);
					g2.fillRect(c*SQUARE_SIZE, r*SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
				} else {
					// Draw numbered tile
					g2.setColor(new Color(150, 150, 255));
					g2.fillRect(c*SQUARE_SIZE, r*SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.black);
					g2.drawString(val.toString(), (offset-15) + c*SQUARE_SIZE, (offset+15) + r*SQUARE_SIZE);
				}
				// Draw Outline
				g2.setColor(Color.black);
				g2.drawRect(c*SQUARE_SIZE, r*SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
			}
		}
	}
}
