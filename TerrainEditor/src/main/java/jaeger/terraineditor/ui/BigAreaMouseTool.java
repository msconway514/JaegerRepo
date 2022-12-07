package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.Tile;
import javafx.scene.input.MouseEvent;

public class BigAreaMouseTool extends MouseTool {

	public BigAreaMouseTool(TileEditorController controller) {
		super(controller);

	}

	@Override
	public void mousePressed(MouseEvent event) {
		mouseArea(event);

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

	private void mouseArea(MouseEvent event) {
		Tile mainTile = controller.getTile(event.getX(), event.getY());
		int colIndex = mainTile.getColumn();
		int rowIndex = mainTile.getRow();
		mainTile.setElevation((int) controller.getElevationSlider().getValue());
			
		for (int count = -1; count < 2; count++) {
			if (App.getTerrainMap().isLocationInGrid(rowIndex - 1, count + colIndex)) {
				Tile tempTile =App.getTerrainMap().getTileAt(rowIndex - 1, count + colIndex);
				tempTile.setElevation((int) controller.getElevationSlider().getValue());
				
			}
		}
		for (int count = -1; count < 2; count = count + 2) {
			if (App.getTerrainMap().isLocationInGrid(rowIndex, colIndex + count)) {
				Tile tempTile = App.getTerrainMap().getTileAt(rowIndex, colIndex + count);
				tempTile.setElevation((int) controller.getElevationSlider().getValue());
				
			}
		}
		for (int count = -1; count < 2; count++) {
			if (App.getTerrainMap().isLocationInGrid(rowIndex + 1, colIndex + count)) {
				Tile tempTile = App.getTerrainMap().getTileAt(rowIndex + 1, colIndex + count);
				tempTile.setElevation((int) controller.getElevationSlider().getValue());
				
			}
		}
		
		controller.getUndoRedoHandler().saveState();
		controller.drawGridOnCanvas();
	}
	
	
}