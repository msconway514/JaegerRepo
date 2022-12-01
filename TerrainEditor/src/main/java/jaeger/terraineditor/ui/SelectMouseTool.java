package jaeger.terraineditor.ui;

import java.util.ArrayList;

import jaeger.terraineditor.datamodel.Tile;
import javafx.scene.input.MouseEvent;

public class SelectMouseTool extends MouseTool {

	private ArrayList<Tile> selectedTiles; 
	
	public SelectMouseTool(TileEditorController controller) {
		super(controller);
		selectedTiles = new ArrayList<>();
	}

	@Override
	public void mousePressed(MouseEvent event) {
		Tile tileToEdit = controller.getTile(event.getX(), event.getY());
				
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
