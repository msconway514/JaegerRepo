package jaeger.terraineditor.datamodel;
import java.util.Stack;

import jaeger.terraineditor.ui.App;
import jaeger.terraineditor.ui.TileEditorController;

//import csc305sample.drawingapp.DrawingCanvas;



public class UndoRedoHandler {
	private Stack<TileEditorController.State> undoStack, redoStack;
	// invariant: The top state of the undoStack always is a copy of the
	// current state of the canvas.
	private TileEditorController controller;
	
	
	/**
	 * Initializes the undoredohandler
	 * @param controller takes in the controller you're working on
	 */
	public UndoRedoHandler(TileEditorController controller) {
		undoStack = new Stack<TileEditorController.State>();
		redoStack = new Stack<TileEditorController.State>();
		this.controller = controller;
		// store the initial state of the canvas on the undo stack
		undoStack.push(controller.createMemento());
	}
	
	/**
	 * Saves the state of the controller
	 */
	public void saveState() {
		TileEditorController.State terrainMapState = controller.createMemento();
		undoStack.push(terrainMapState);
		redoStack.clear();
	}
	
	/**
	 * undoes the most recent action
	 */
	public void undo() {
		if (undoStack.size() == 1) // only the current state is on the stack
			return;

		TileEditorController.State terrainMapState = undoStack.pop();
		redoStack.push(terrainMapState);
		controller.restoreState(undoStack.peek());
	}
	
	/**
	 * re-does the most recent action
	 */
	public void redo() {
		if (redoStack.isEmpty())
			return;

		TileEditorController.State terrainMapState = redoStack.pop();
		undoStack.push(terrainMapState);
		controller.restoreState(terrainMapState);
	}
	
	
	
}
