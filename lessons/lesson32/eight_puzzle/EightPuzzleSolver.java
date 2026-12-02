import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.Iterator;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class EightPuzzleSolver extends JFrame {
	boolean isRunning = false; // true if the simulator is playing, false if stopped
	int fps = 0;
	
	protected JPanel menu;      // the JPanel holding the top menu buttons

	protected JLabel steps;     // A label displaying numSteps
	protected JLabel states;     // A label displaying numSteps
	protected Font uiFont; // the Font to use for UI elements
	
	protected EightPuzzlePanel eightPuzzlePanel;
	protected Iterable<DirectedEdge<EPState>> solution = null;
	protected Iterator<DirectedEdge<EPState>> curEdge = null;
	private int numSteps = 0;

	private EPStateSpace stateSpace;

	/** Basic Simulator - must give the desired FPS to run at **/
	public EightPuzzleSolver() {
		createMenu();

		stateSpace = new EPStateSpace(3);
		
		eightPuzzlePanel = new EightPuzzlePanel(stateSpace.initialState());
		this.add(eightPuzzlePanel);
		
		/** Select Heuristic **/
		BestFirstSearch.Evaluation<EPState> evaluation = (s, g) -> {
			return MisplacedTileHeuristic.h(s);
		};
		
		/** Select search algorithm **/
		var searchAlgorithm = new BestFirstSearch<EPState>(stateSpace, stateSpace.initialState(), 
									stateSpace.goalState(), evaluation);

		solution = searchAlgorithm.path();
		if (solution != null) {
			curEdge = solution.iterator();
			states.setText("States: " + searchAlgorithm.iters());
		} else {
			curEdge = null;
			states.setText("States: 0");
		}
		// System.out.println("> Solution Length: " + solution.size());

		this.pack();
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	/** Creates the top menu bar with buttons **/
	protected void createMenu() {
		menu = new JPanel();
		this.add(menu, BorderLayout.PAGE_START);

		uiFont = new Font("Source Sans 3", Font.BOLD, 24);
		
		JButton step = new JButton("Step");
		step.addActionListener(e -> step() );
		step.setFont(uiFont);
		step.setBackground(new Color(50, 200, 50));
		menu.add(step);
		
		JButton play = new JButton("Play");
		play.addActionListener(e -> play());
		play.setFont(uiFont);
		play.setBackground(new Color(50, 200, 50));
		menu.add(play);

		JButton fast = new JButton("Fast");
		fast.addActionListener(e -> fast());
		fast.setFont(uiFont);
		fast.setBackground(new Color(50, 200, 50));
		menu.add(fast);
		
		JButton stop = new JButton("Stop");
		stop.addActionListener(e -> stop());
		stop.setFont(uiFont);
		stop.setBackground(new Color(200, 200, 200));
		menu.add(stop);

		JButton reset = new JButton("Reset");
		reset.addActionListener(e -> reset());
		reset.setFont(uiFont);
		reset.setBackground(new Color(255, 50, 50));
		menu.add(reset);

		steps = new JLabel("Steps: 0");
		steps.setFont(uiFont);
		menu.add(this.steps);

		states = new JLabel("States: 0");
		states.setFont(uiFont);
		menu.add(this.states);
	}
	
	/** reset() : reset the simulator **/
	protected void reset() {
		stop();
		eightPuzzlePanel.setState(stateSpace.initialState());
		if (solution != null) curEdge = solution.iterator();
		numSteps = 0;
		this.repaint();
	}
	
	/** step() : make the simulator advance one frame **/
	protected void step() {
		this.isRunning = false;
		this.update();
	}
	
	/** play() : start the simulator playing at normal fps **/
	protected void play() {
		this.isRunning = true;
		this.fps = 2;
	}

	protected void fast() {
		this.isRunning = true;
		this.fps = 20;
	}
	
	/** stop() : stop the simulator **/
	protected void stop() {
		this.isRunning = false;
	}
	
	/** update() : called on each frame
	 *  override to implement specific behavior
	 *  (will redraw the window after this call)
	 */
	protected void update() {
		if (solution == null) {
			this.steps.setText("No Solution Found");
		} else if (curEdge.hasNext()) {
			eightPuzzlePanel.setState(curEdge.next().to());
			this.steps.setText(String.format("Steps: %d     ", ++numSteps));
		}
		this.repaint();
	}
	
	/** run() : starts an infinite loop to manage the simulator
	 *  (calls update according to the current FPS - if running)
	 */
	public void run() {
		try {
			while (true) {
				if (isRunning){
					update();
				}
				Thread.sleep(isRunning ? 1000 / fps : 100);
			}
		} catch (InterruptedException e) {
			System.err.println(e.getMessage());
			return;
		}
	}
	
	public static void main(String[] args) {
		var eightPuzzle = new EightPuzzleSolver();
		eightPuzzle.run();
	}
}
