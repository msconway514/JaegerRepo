package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.Tile;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public class HeightPenMouseTool extends MouseTool {

	public HeightPenMouseTool(TileEditorController controller) {
		super(controller);
	}

	@Override
	public void mousePressed(MouseEvent event) {
		applyPen(event);
	}

	@Override
	public void mouseReleased(MouseEvent event) {

	}

	@Override
	public void mouseDragged(MouseEvent event) {
		applyPen(event);
	}

	@Override
	public void mouseMoved(MouseEvent event) {

	}
	
	/**
	 * Sets a selected tile to be a specified elevation
	 * @param event- mouse event
	 */
	private void applyPen(MouseEvent event) {
		Tile tileToEdit = controller.getTile(event.getX(), event.getY());
		if (tileToEdit != null) {
			int oldElevation = tileToEdit.getElevation();
			int newElevation = (int) controller.getElevationSlider().getValue();
			if (oldElevation != newElevation) {
				tileToEdit.setElevation(newElevation);			
				controller.getUndoRedoHandler().saveState();
				controller.drawGridOnCanvas();
			} 
		}
	}
}
