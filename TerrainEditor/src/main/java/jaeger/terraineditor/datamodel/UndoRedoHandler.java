package jaeger.terraineditor.datamodel;
import java.util.Stack;

import jaeger.terraineditor.ui.App;

//import csc305sample.drawingapp.DrawingCanvas;



public class UndoRedoHandler {
	private Stack<TerrainMap.State> undoStack, redoStack;
	// invariant: The top state of the undoStack always is a copy of the
	// current state of the canvas.
	private TerrainMap map;
	
	
	public UndoRedoHandler(TerrainMap map) {
		undoStack = new Stack<TerrainMap.State>();
		redoStack = new Stack<TerrainMap.State>();
		this.map = map;
		// store the initial state of the canvas on the undo stack
		undoStack.push(map.createMemento());
	}
	
	public void saveState() {
		TerrainMap.State terrainMapState = map.createMemento();
		undoStack.push(terrainMapState);
		redoStack.clear();
	}
	
	
	public void undo() {
		if (undoStack.size() == 1) // only the current state is on the stack
			return;

		TerrainMap.State terrainMapState = undoStack.pop();
		redoStack.push(terrainMapState);
//		map.restoreState(undoStack.peek());
	}
	
	
	public void redo() {
		if (redoStack.isEmpty())
			return;

		TerrainMap.State terrainMapState = redoStack.pop();
		undoStack.push(terrainMapState);
//		map.restoreState(terrainMapState);
	}
	
	
	
}
