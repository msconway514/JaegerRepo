package jaeger.terraineditor.ui;

import javafx.scene.input.MouseEvent;

public abstract class MouseTool {
	
	public abstract void mousePressed(MouseEvent event);
	public abstract void mouseReleased(MouseEvent event);
	public abstract void mouseDragged(MouseEvent event);
	public abstract void mouseMoved(MouseEvent event);
	
}
