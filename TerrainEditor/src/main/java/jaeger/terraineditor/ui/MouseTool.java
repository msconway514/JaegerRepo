package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public abstract class MouseTool {

	protected TileEditorController controller;
	
	public MouseTool(TileEditorController controller) {
		this.controller = controller;
	}
	
	/**
	 * Handles what happens when the mouse is pressed 
	 * @param event- a mouse event 
	 */
	public abstract void mousePressed(MouseEvent event);
	
	/**
	 * Handles what happens when the mouse is released 
	 * @param event- a mouse event 
	 */
	public abstract void mouseReleased(MouseEvent event);
	
	/**
	 * Handles what happens when the mouse is dragged 
	 * @param event- a mouse event 
	 */
	public abstract void mouseDragged(MouseEvent event);
	
	/**
	 * Handles what happens when the mouse is moved 
	 * @param event- a mouse event 
	 */
	public abstract void mouseMoved(MouseEvent event);
	
}
