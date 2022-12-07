package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public abstract class MouseTool {

	protected TileEditorController controller;
	
	public MouseTool(TileEditorController controller) {
		this.controller = controller;
	}
	
	public abstract void mousePressed(MouseEvent event);
	public abstract void mouseReleased(MouseEvent event);
	public abstract void mouseDragged(MouseEvent event);
	public abstract void mouseMoved(MouseEvent event);
	
}
