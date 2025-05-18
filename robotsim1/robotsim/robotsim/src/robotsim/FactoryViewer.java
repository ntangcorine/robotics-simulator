package robotsim;

import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.Timer;

import fr.tp.inf112.projects.canvas.controller.Observer;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;

public class FactoryViewer extends JPanel implements Observer{

	 private final Factory factory;
	 private Timer animationTimer;
	 private JMenuItem startAnimationItem;
	 private JMenuItem stopAnimationItem;
	 public FactoryViewer(Factory factory) {
	        this.factory = factory;
	        setupMenuBar();       // Add menu to CanvasViewer window
	        setupTimer();
	        CanvasViewer viewer = new CanvasViewer(factory);
	        factory.addObserver(viewer);
	    }

	    private void setupMenuBar() {
	        CanvasViewer viewer = new CanvasViewer(factory); // already a JFrame
	        JMenuBar menuBar = new JMenuBar();
	        JMenu animationMenu = new JMenu("Animation");

	        startAnimationItem = new JMenuItem("Start Animation");
	        stopAnimationItem = new JMenuItem("Stop Animation");
	        stopAnimationItem.setEnabled(false);

	        startAnimationItem.addActionListener(e -> startAnimation());
	        stopAnimationItem.addActionListener(e -> stopAnimation());

	        animationMenu.add(startAnimationItem);
	        animationMenu.add(stopAnimationItem);
	        menuBar.add(animationMenu);

	        viewer.setJMenuBar(menuBar); // use CanvasViewer's JFrame directly
	    }

	    private void setupTimer() {
	    	Timer timer = new Timer(300, e -> {
	    	    if (factory.isSimulationStarted()) {
	    	        factory.behave();           // This calls robot.behave()
	    	        factory.notifyObservers();  // This refreshes the canvas
	    	    }
	    	});
	    	timer.start();
	    }

	    private void startAnimation() {
	        factory.startSimulation();
	        startAnimationItem.setEnabled(false);
	        stopAnimationItem.setEnabled(true);
	    }

	    private void stopAnimation() {
	        factory.stopSimulation();
	        startAnimationItem.setEnabled(true);
	        stopAnimationItem.setEnabled(false);
	    }

		@Override
		public void modelChanged() {
			repaint();
			
		}

}
