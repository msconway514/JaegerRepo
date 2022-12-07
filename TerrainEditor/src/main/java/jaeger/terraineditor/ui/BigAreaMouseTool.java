package jaeger.terraineditor.ui;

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
		//Tile mainTile = controller.getTileAt(event.getX(), event.getY());

	}
}