package jaeger.terraineditor.ui;

import java.util.ArrayList;

import jaeger.terraineditor.datamodel.Tile;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public class SelectMouseTool extends MouseTool {

	private ArrayList<Tile> selectedTiles; 
	private int startRowNum;
	private int startColNum;

	/**
	 * initializes the selectMouseTool
	 * @param controller the TileEditorController you're working on
	 */
	public SelectMouseTool(TileEditorController controller) {
		super(controller);
		selectedTiles = new ArrayList<>();
		startRowNum = -1;
		startColNum = -1;
	}
	
	/**
	 * returns an ArrayList of selected tiles
	 * @return the ArrayList of selected tiles
	 */
	public ArrayList<Tile> getSelectedTiles() {
		return selectedTiles;	
	}
	
	/**
	 * clear the ArrayList of selected tiles
	 */
	public void deselectAll() {
		selectedTiles.clear();
	}

	@Override
	public void mousePressed(MouseEvent event) {
		Tile startTile = controller.getTile(event.getX(), event.getY());
		startColNum = startTile.getColumn();
		startRowNum = startTile.getRow();
		
	}

	@Override
	public void mouseReleased(MouseEvent event) {
		selectHighlightedArea(event);
	}

	@Override
	public void mouseDragged(MouseEvent event) {

	}

	@Override
	public void mouseMoved(MouseEvent event) {

	}
	
	/**
	 * changes the height of all highlighted tiles
	 * @param event the highlight fill button getting pushed
	 */
	private void selectHighlightedArea(MouseEvent event) {
		Tile endTile = controller.getTile(event.getX(), event.getY());
		if (endTile != null) {
			int endRowNum = endTile.getRow();
			int endColNum = endTile.getColumn();
			int lowRowNum = -1;
			int highRowNum = -1;
			int lowColNum = -1;
			int highColNum = -1;

			if (startRowNum == endRowNum && endColNum == startColNum) {
				if (selectedTiles.contains(endTile)) {
					selectedTiles.remove(endTile);
				} else {
					selectedTiles.add(endTile);
				}
			} else if (App.getTerrainMap().isLocationInGrid(startRowNum, startColNum)
					&& App.getTerrainMap().isLocationInGrid(endRowNum, endRowNum)) {
				if (startRowNum < endRowNum) {
					lowRowNum = startRowNum;
					highRowNum = endRowNum;
				} else {
					lowRowNum = endRowNum;
					highRowNum = startRowNum;
				}
				if (startColNum < endColNum) {
					lowColNum = startColNum;
					highColNum = endColNum;
				} else {
					lowColNum = endColNum;
					highColNum = startColNum;
				}

				for (int rowIndex = lowRowNum; rowIndex < highRowNum + 1; rowIndex++) {
					for (int colIndex = lowColNum; colIndex < highColNum + 1; colIndex++) {
						if (selectedTiles.contains(App.getTerrainMap().getTileAt(rowIndex, colIndex))) {
							selectedTiles.remove(App.getTerrainMap().getTileAt(rowIndex, colIndex));
						} else {
							selectedTiles.add(App.getTerrainMap().getTileAt(rowIndex, colIndex));
						}
					}
				}
			}
			controller.getUndoRedoHandler().saveState();
			controller.drawGridOnCanvas();
		}
	}

}
