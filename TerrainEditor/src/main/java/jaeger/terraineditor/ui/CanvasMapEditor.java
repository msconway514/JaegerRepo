package jaeger.terraineditor.ui;

public class CanvasMapEditor {
	private MouseTool currentTool;
	
	public CanvasMapEditor(MouseTool startingTool) {
		this.currentTool = startingTool;
	}

	public MouseTool getCurrentTool() {
		return currentTool;
	}

	public void setCurrentTool(MouseTool currentTool) {
		this.currentTool = currentTool;
	}

}
