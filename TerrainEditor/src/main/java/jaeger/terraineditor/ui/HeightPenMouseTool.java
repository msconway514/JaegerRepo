package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.Tile;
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
	
	private void applyPen(MouseEvent event) {
		Tile tileToEdit = controller.getTile(event.getX(), event.getY());
		if (tileToEdit != null) {
			tileToEdit.setElevation((int) controller.getElevationSlider().getValue());
			controller.drawGridOnCanvas();
		}
	}
	
	

}
