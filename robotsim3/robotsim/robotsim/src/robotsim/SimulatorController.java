package robotsim;
import java.util.HashSet;
import java.util.Set;
import fr.tp.inf112.projects.canvas.controller.*;
import fr.tp.inf112.projects.canvas.model.Canvas;
import fr.tp.inf112.projects.canvas.model.CanvasPersistenceManager;

public class SimulatorController implements CanvasViewerController {
	private boolean start = true;
	private Factory model; // Reference to your model
    private final Set<Observer> observers = new HashSet<>();
    private boolean isSimulationRunning;
    
    public SimulatorController(Factory model) {
        this.model = model;
        this.isSimulationRunning = false;
        
        // Set up model observation if needed
    }
    
    // Implement Observable interface methods
    @Override
    public boolean addObserver(Observer observer) {
        observers.add(observer);
        return true;
    }
    
    @Override
    public boolean removeObserver(Observer observer) {
        observers.remove(observer);
        return true;
    }
    
	@Override
	public Canvas getCanvas() {
		return model;
	}

	@Override
	public void setCanvas(Canvas canvasModel) {
		if (model != null && !start) {
			model.cleanup();
		}
		model = (Factory) canvasModel;
		start = start ? false : start;
		
	}

	@Override
	public CanvasPersistenceManager getPersistenceManager() {
		return null;
	}

	@Override
	public void startAnimation() {
		isSimulationRunning = true;
		model.startSimulation();
        new Thread(() -> {
            while (isSimulationRunning) {
                model.behave();
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        }).start();
		
	}

	@Override
	public void stopAnimation() {
		 isSimulationRunning = false;
	        model.stopSimulation();
	}

	@Override
    public boolean isAnimationRunning() {
        return isSimulationRunning;
    }

}
