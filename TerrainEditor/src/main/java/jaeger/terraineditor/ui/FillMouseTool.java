package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.Tile;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public class FillMouseTool extends MouseTool {

	public FillMouseTool(TileEditorController controller) {
		super(controller);
	}

	@Override
	public void mousePressed(MouseEvent event) {
		fill(event);

	}

	@Override
	public void mouseReleased(MouseEvent event) {
	}

	@Override
	public void mouseDragged(MouseEvent event) {
	}

	@Override
	public void mouseMoved(MouseEvent event) {
	}
	
	/**
	 * Sets all the selected tiles to be a specified elevation
	 * @param event- mouse event
	 */
	private void fill(MouseEvent event) {
		int tileHeightToEdit = controller.getTile(event.getX(), event.getY()).getElevation();
		for (int rowIndex = 0; rowIndex < App.getTerrainMap().getNumRows(); rowIndex++) {
			for (int colIndex = 0; colIndex < App.getTerrainMap().getNumColumns(); colIndex++) {
				if(App.getTerrainMap().getTileAt(rowIndex, colIndex).getElevation() == tileHeightToEdit) {
					App.getTerrainMap().getTileAt(rowIndex, colIndex).setElevation((int) controller.getElevationSlider().getValue());
					
				}
			}
		}
		controller.getUndoRedoHandler().saveState();
		controller.drawGridOnCanvas();
	}
}
