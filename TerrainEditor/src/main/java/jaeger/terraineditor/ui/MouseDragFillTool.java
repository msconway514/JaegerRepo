package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.Tile;
import javafx.scene.input.MouseEvent;

public class MouseDragFillTool extends MouseTool {

	private int startRowNum;
	private int startColNum;
	private boolean pressedInFigure;

	public MouseDragFillTool(TileEditorController controller) {
		super(controller);
		startRowNum = -1;
		startColNum = -1;
		;
		pressedInFigure = false;
	}

	@Override
	public void mousePressed(MouseEvent event) {
		Tile startTile = controller.getTile(event.getX(), event.getY());
		startColNum = startTile.getColumn();
		startRowNum = startTile.getRow();
	}

	@Override
	public void mouseReleased(MouseEvent event) {
		fillHighlightedArea(event);
	}

	@Override
	public void mouseDragged(MouseEvent event) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseMoved(MouseEvent event) {
		// TODO Auto-generated method stub

	}
	
	/**
	 * Fills a highlighted area to a set elevation
	 * @param event- mouse event 
	 */
	private void fillHighlightedArea(MouseEvent event) {
		Tile endTile = controller.getTile(event.getX(), event.getY());
		if (endTile != null) {
			int endRowNum = endTile.getRow();
			int endColNum = endTile.getColumn();
			int lowRowNum = -1;
			int highRowNum = -1;
			int lowColNum = -1;
			int highColNum = -1;

			if (startRowNum == endRowNum && endColNum == startColNum) {
				App.getTerrainMap().getTileAt(endRowNum, endColNum)
						.setElevation((int) controller.getElevationSlider().getValue());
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
						App.getTerrainMap().getTileAt(rowIndex, colIndex)
								.setElevation((int) controller.getElevationSlider().getValue());
					}
				}
			}
			controller.getUndoRedoHandler().saveState();
			controller.drawGridOnCanvas();
		}
	}
}
