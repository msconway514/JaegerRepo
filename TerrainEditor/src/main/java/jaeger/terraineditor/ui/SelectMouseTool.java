package jaeger.terraineditor.ui;

import java.util.ArrayList;

import jaeger.terraineditor.datamodel.Tile;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import javafx.scene.input.MouseEvent;

public class SelectMouseTool extends MouseTool {

	private ArrayList<Tile> selectedTiles; 
	
	public SelectMouseTool(TileEditorController controller) {
		super(controller);
		selectedTiles = new ArrayList<>();
	}
	
	/**
	 * Getter method for the selected tiles
	 * @return- an ArrayList of the selected tiles
	 */
	public ArrayList<Tile> getSelectedTiles() {
		return selectedTiles;	
	}
	
	/**
	 * Deselects all of the selected tiles
	 */
	public void deselectAll() {
		selectedTiles.clear();
	}

	@Override
	public void mousePressed(MouseEvent event) {
		Tile tileToEdit = controller.getTile(event.getX(), event.getY());
		if (selectedTiles.contains(tileToEdit)) {
			selectedTiles.remove(tileToEdit);
		} else {
			selectedTiles.add(tileToEdit);
		}
		
		controller.drawGridOnCanvas();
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

}
