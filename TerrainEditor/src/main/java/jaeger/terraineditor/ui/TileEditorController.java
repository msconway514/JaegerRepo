package jaeger.terraineditor.ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

import jaeger.terraineditor.datamodel.OBJExporter;
import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.TerrainMapIO;
import jaeger.terraineditor.datamodel.Tile;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import jaeger.terraineditor.ui.App.State;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Slider;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

public class TileEditorController {

	private Tile hoverTile;
	private MouseTool currentTool;
	private final int ELEVATION = 50;
	private UndoRedoHandler undoRedoHandler;

	@FXML
	private ToggleGroup ToolButtonGroup;
	@FXML
	private CheckBox showHeightCheckBox;
	@FXML
	private Button switchViewButton;
	@FXML
	private Slider elevationSlider;
	@FXML
	private Canvas tileGridCanvas;
	@FXML
	private Button exportButton;

	@FXML
	private ToggleButton toolButtonHeightPen;
	@FXML
	private ToggleButton toolButtonSelect;
	@FXML
	private ToggleGroup toolButtonToggleGroup;
	@FXML
	private ToggleButton toolButtonDeselectTiles;
	@FXML
	private ToggleButton fillHeightTool;

	// FXML initializer and event handlers

	@FXML
	private void initialize() {
		App.getMainWindow().setTitle("Grid Editor");
		showHeightCheckBox.setVisible(true);
		drawGridOnCanvas();
		currentTool = new HeightPenMouseTool(this);
		elevationSlider.valueProperty()
				.addListener((observable, oldValue, newValue) -> handleElevationSliderChange(oldValue, newValue));
		undoRedoHandler = new UndoRedoHandler(this);
	}

	private void handleElevationSliderChange(Number oldValue, Number newValue) {
		// if you're on the selection tool, then change the grid cells?
		for (Tile selectedTile : getSelectedTilesFromSelectionTool()) {
			selectedTile.setElevation((int) getElevationSlider().getValue());
		}
		drawGridOnCanvas();
	}

	@FXML
	private void sliderMouseReleasedAction(MouseEvent event) {
		if (!getSelectedTilesFromSelectionTool().isEmpty()) {
			undoRedoHandler.saveState();
		}
	}

	private ArrayList<Tile> getSelectedTilesFromSelectionTool() {
		if (currentTool instanceof SelectMouseTool) {
			return ((SelectMouseTool) currentTool).getSelectedTiles();
		} else {
			return new ArrayList<Tile>(); // if the selection tool is not active, then no tiles should be selected.
		}

	}

	@FXML
	void activateToolHeightPen(ActionEvent event) {
		currentTool = new HeightPenMouseTool(this);
		drawGridOnCanvas();
	}

	@FXML
	void activateToolSelect(ActionEvent event) {
		currentTool = new SelectMouseTool(this);
		drawGridOnCanvas();
	}
	
	@FXML
	void mountainActionButton(ActionEvent event) {
		currentTool = new MountainMouseTool(this);
		drawGridOnCanvas();
	}

	@FXML
	void deselectAllAction(ActionEvent event) {
		if (currentTool instanceof SelectMouseTool) {
			((SelectMouseTool) currentTool).deselectAll();
		}
		drawGridOnCanvas();
	}

	@FXML
	void switchViewAction(ActionEvent event) {
		App.switchToThreeDimensional();
	}

	@FXML
	void handleCanvasMousePress(MouseEvent event) {
		currentTool.mousePressed(event);
	}

	@FXML
	void handleCanvasMouseRelease(MouseEvent event) {
		currentTool.mouseReleased(event);
	}

	@FXML
	void handleCanvasDrag(MouseEvent event) {
		currentTool.mouseDragged(event);
	}

	@FXML
	void handleCanvasMove(MouseEvent event) {
		currentTool.mouseMoved(event);
	}

	@FXML
	void handleCanvasHover(MouseEvent event) {
		double x = event.getX();
		double y = event.getY();
		Tile tileToEdit = getTile(x, y);
		if (tileToEdit != null) {
			hoverTile = tileToEdit;
			drawGridOnCanvas();
		}
	}

	@FXML
	void switchToWelcome(ActionEvent event) {
		App.switchToWelcome();
	}

	@FXML
	void switchToAbout(ActionEvent event) {
		App.switchToAbout();
	}

	@FXML
	void showHeightAction(ActionEvent event) {
		drawGridOnCanvas();
	}

	@FXML
	void quit(ActionEvent event) {
		Platform.exit();
	}

	@FXML
	void randomizeAction(ActionEvent event) {
		TerrainMap map = App.getTerrainMap();
		map.randomize();
		undoRedoHandler.saveState();
		drawGridOnCanvas();
	}

	@FXML
	void smoothAction(ActionEvent event) {
		TerrainMap map = App.getTerrainMap();
		map.smooth();
		undoRedoHandler.saveState();
		drawGridOnCanvas();
	}

	@FXML
	void saveFileAsAction(ActionEvent event) {
		FileChooser saveChooser = new FileChooser();
		FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Terrain Maps (*.terrainmap)",
				"*.terrainmap");
		saveChooser.getExtensionFilters().add(extFilter);
		File outputFile = saveChooser.showSaveDialog(App.getMainWindow());
		if (outputFile != null) {
			TerrainMap map = App.getTerrainMap();
			try {
				TerrainMapIO.saveTerrainMapAsJSONFile(map, outputFile);
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "An I/O error occurred while trying to save this file.").showAndWait();
			}
		}
	}

	@FXML
	void openFileAction(ActionEvent event) {
		FileChooser openChooser = new FileChooser();
		FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Terrain Map (*.terrainmap)",
				"*.terrainmap");
		openChooser.getExtensionFilters().add(extFilter);
		File inputFile = openChooser.showOpenDialog(App.getMainWindow());
		if (inputFile != null) {
			try {
				TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
				App.setTerrainMap(map); // Check if matches with tile array in terrain map
				drawGridOnCanvas();
			} catch (FileNotFoundException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			}
		}
	}

	@FXML
	void saveActionOBJ(ActionEvent event) throws IOException {
		FileChooser saveChooser = new FileChooser();
		FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Terrain Object (*.obj)", "*.obj");
		saveChooser.getExtensionFilters().add(extFilter);
		File outputFile = saveChooser.showSaveDialog(App.getMainWindow());
		if (outputFile != null) {
			TerrainMap map = App.getTerrainMap();
			try {
				OBJExporter.exportAsOBJ(map, outputFile);
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "An I/O error occurred while trying to save this file.").showAndWait();
			}
		}

	}

	@FXML
	void resetMapAction(ActionEvent event) {
		TerrainMap map = App.getTerrainMap();
		for (int r = 0; r < map.getNumRows(); r++) {
			for (int c = 0; c < map.getNumColumns(); c++) {
				Tile tile = map.getTileAt(r, c);
				tile.setElevation(ELEVATION);
			}
		}
		drawGridOnCanvas();
	}

	@FXML
	void actionResize(ActionEvent event) {
		TerrainMap map = App.getTerrainMap();
		TextInputDialog tidRows = new TextInputDialog("" + map.getNumRows());
		tidRows.setTitle("Resize");
		tidRows.setHeaderText("Enter new number of rows: ");
		tidRows.setContentText("Please enter a number 1-50:");
		Optional<String> resultRows = tidRows.showAndWait();

		try {
			if (resultRows.isPresent()) {
				String numRowsText = resultRows.get();
				int newNumRows = Integer.parseInt(numRowsText);

				TextInputDialog tidCols = new TextInputDialog("" + map.getNumColumns());
				tidCols.setTitle("Resize");
				tidCols.setHeaderText("Enter new number of cols: ");
				tidCols.setContentText("Please enter a number 1-50:");
				Optional<String> resultCols = tidCols.showAndWait();

				if (resultCols.isPresent()) {
					String numColsText = resultCols.get();
					int newNumCols = Integer.parseInt(numColsText);
					if (newNumRows > 0 && newNumCols > 0 && newNumRows < 51 && newNumCols < 51) {
						map.resize(newNumRows, newNumCols);
					} else {
						new Alert(AlertType.WARNING, "Please enter a valid number 1-50.");
					}
					undoRedoHandler.saveState();

					drawGridOnCanvas();
				}
			}
		} catch (NumberFormatException ex) {
			new Alert(AlertType.WARNING, "Please enter a valid number.");
		}
	}
	
	/**
	 * Draws the terrain map grid on the canvas using the tile array
	 */
	void drawGridOnCanvas() {
		TerrainMap map = App.getTerrainMap();
		GraphicsContext gc = tileGridCanvas.getGraphicsContext2D();
		gc.clearRect(0, 0, tileGridCanvas.getWidth(), tileGridCanvas.getHeight());
		double tileSize = getTileSize();

		for (int r = 0; r < map.getNumRows(); r++) {
			for (int c = 0; c < map.getNumColumns(); c++) {
				Tile tile = map.getTileAt(r, c);
				int elevation = tile.getElevation();
				ArrayList<Tile> selectedTiles = getSelectedTilesFromSelectionTool();
				if (selectedTiles.contains(tile)) {
					gc.setStroke(Color.BLUE);
				} else {
					gc.setStroke(Color.FORESTGREEN);
				}
				int rgbVal = tile.getElevation();
				Color color = Color.rgb(rgbVal, rgbVal, rgbVal);
				gc.setFill(color); // should depend on tile's elevation
				double x = tileSize * c;
				double y = tileSize * r;
				gc.strokeRect(x + 1, y + 1, tileSize - 2, tileSize - 2);
				gc.fillRect(x + 1, y + 1, tileSize - 2, tileSize - 2);
				if (tile.equals(hoverTile)) {
					gc.setStroke(Color.RED);
					gc.strokeRect(x + 2, y + 2, tileSize - 4, tileSize - 4);
				}

				if (showHeightCheckBox.isSelected()) {
					if (elevation > 150) {
						gc.setFill(Color.BLACK);
					} else {
						gc.setFill(Color.WHITE);
					}
					gc.fillText("" + elevation, (x + tileSize / 6), (y + tileSize / 2));
				}
			}
		}
	}
	
	/**
	 * Returns the tile at a given location
	 * @param x- the x coordinate of the mouse
	 * @param y- the y coordinate of the mouse
	 * @return- the tile at the location specified
	 */
	Tile getTile(double x, double y) {
		double tileSize = getTileSize();
		int colNum = (int) (x / tileSize);
		int rowNum = (int) (y / tileSize);
		return App.getTerrainMap().getTileAt(rowNum, colNum);
	}
	
	/**
	 * Finds the size of the tiles
	 * @return- the size of the tiles
	 */
	private double getTileSize() {
		TerrainMap map = App.getTerrainMap();
		double canvasWidth = tileGridCanvas.getWidth();
		double canvasHeight = tileGridCanvas.getHeight();
		double tileSizeW = canvasWidth / map.getNumColumns();
		double tileSizeH = canvasHeight / map.getNumRows();
		double tileSize = Math.min(tileSizeW, tileSizeH);
		return tileSize;

	}
	
	/**
	 * Getter method for the elevation slider
	 * @return- the elevation slider
	 */
	Slider getElevationSlider() {
		return elevationSlider;
	}

	@FXML
	void areaActionButton(ActionEvent event) {
		currentTool = new BigAreaMouseTool(this);
		drawGridOnCanvas();
	}

	@FXML
	void activateToolFill(ActionEvent event) {
		currentTool = new FillMouseTool(this);
		drawGridOnCanvas();
	}
	
	 @FXML
	    void actionHighlightFillTool(ActionEvent event) {
		 currentTool = new MouseDragFillTool(this);
			drawGridOnCanvas();
	    }
	 
	/**
	 * Getter method for the undo redo handler
	 * @return- the undo redo handler
	 */
	public UndoRedoHandler getUndoRedoHandler() {
		return undoRedoHandler;
	}

	@FXML
	void undoAction(ActionEvent event) {
		getUndoRedoHandler().undo();
	}

	@FXML
	void redoAction(ActionEvent event) {
		getUndoRedoHandler().redo();
	}
	
	public State createMemento() {
		return new State();
	}

	public void restoreState(State terrainmapState) {
		terrainmapState.restore();
		drawGridOnCanvas();
	}

	public class State {
		private TerrainMap map;

		public State() {
			map = (TerrainMap) App.getTerrainMap().clone();
		}

		public void restore() {
			App.setTerrainMap((TerrainMap) map.clone());

		}
	}
	
	

}