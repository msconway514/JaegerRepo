//package jaeger.terraineditor.datamodel;
//import java.util.Stack;
//
//import csc305sample.drawingapp.DrawingCanvas;
//
//
//
//public class UndoRedoHandler {
//	private Stack<TerrainMap> undoStack, redoStack;
//	// invariant: The top state of the undoStack always is a copy of the
//	// current state of the canvas.
//	private TerrainMap map;
//	
//	
//	public UndoRedoHandler(TerrainMap map) {
//		undoStack = new Stack<TerrainMap.State>();
//		redoStack = new Stack<TerrainMap.State>();
//		this.map = map;
//		// store the initial state of the canvas on the undo stack
//		undoStack.push(map.getTileArray());
//	}
//	
//	public void saveState() {
//		DrawingCanvas.State canvasState = map.createMemento();
//		undoStack.push(canvasState);
//		redoStack.clear();
//	}
//	
//	
//	public void undo() {
//		if (undoStack.size() == 1) // only the current state is on the stack
//			return;
//
//		DrawingCanvas.State canvasState = undoStack.pop();
//		redoStack.push(canvasState);
////		map.restoreState(undoStack.peek());
//	}
//	
//	
//	public void redo() {
//		if (redoStack.isEmpty())
//			return;
//
//		DrawingCanvas.State canvasState = redoStack.pop();
//		undoStack.push(canvasState);
//		map.restoreState(canvasState);
//	}
//	
//	
//	
//}
