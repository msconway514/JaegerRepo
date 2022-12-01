package jaeger.terraineditor.ui;

import java.util.ArrayList;

import jaeger.terraineditor.datamodel.Tile;
import javafx.scene.input.MouseEvent;

public class SelectMouseTool extends MouseTool {

	public SelectMouseTool(TileEditorController controller) {
		super(controller);
	}

	private ArrayList<Tile> selectedTiles; 
	
	public ArrayList<Tile> getSelectedTiles() {
		return selectedTiles;
	}

	@Override
	public void mousePressed(MouseEvent event) {
		Tile tileToEdit = controller.getTile(event.getX(), event.getY());
		selectedTiles.add(tileToEdit);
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
