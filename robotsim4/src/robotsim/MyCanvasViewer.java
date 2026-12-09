package robotsim;

import javax.swing.JFrame;

import fr.tp.inf112.projects.canvas.controller.Observer;
import fr.tp.inf112.projects.canvas.model.Canvas;
import fr.tp.inf112.projects.canvas.view.CanvasPanel;
import fr.tp.inf112.projects.canvas.view.CanvasViewer;

public class MyCanvasViewer extends JFrame implements Observer {
    private CanvasPanel canvasPanel;

    public MyCanvasViewer(Canvas canvas) {
        this.canvasPanel = new CanvasPanel((CanvasViewer) canvas);
        setContentPane(canvasPanel);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void modelChanged() {
        canvasPanel.repaint(); 
    }
    
}

