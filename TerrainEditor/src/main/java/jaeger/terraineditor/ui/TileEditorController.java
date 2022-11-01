package jaeger.terraineditor.ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.TerrainMapIO;
import jaeger.terraineditor.datamodel.Tile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

public class TileEditorController {

    @FXML
    private ToggleGroup ToolButtonGroup;

    @FXML
    private Slider elevationSlider;

    @FXML
    private Canvas tileGridCanvas;
    
    @FXML 
    private Label heightLabel;
    
    @FXML 
    private ToggleButton editTileButton; 
    
    @FXML
    private Button openFileButton;
    
    @FXML
    private Button saveFileAsButton;

    @FXML 
    private void initialize() {
    	TerrainMap map = App.getTerrainMap();
    	
    	elevationSlider.setVisible(false);
    	heightLabel.setVisible(false); 

    	GraphicsContext gc = tileGridCanvas.getGraphicsContext2D();
    	double canvasWidth = tileGridCanvas.getWidth();
    	double canvasHeight = tileGridCanvas.getHeight();
    	double tileWidth = canvasWidth / map.getNumColumns();
    	double tileHeight = canvasHeight / map.getNumRows();
    	
    	for (int r = 0; r < map.getNumRows(); r++) {
    		for (int c = 0; c < map.getNumColumns(); c++) {
    			Tile tile = map.getTileAt(r, c);
    			
    	    	gc.setStroke(Color.GREEN);
    	    	int rgbVal = tile.getElevation();
    	    	Color color = Color.rgb(rgbVal, rgbVal, rgbVal);
    	    	gc.setFill(color); // should depend on tile's elevation
    	    	double x = tileWidth * c;
    	    	double y = tileHeight * r;
    	    	gc.strokeRect(x, y, tileWidth, tileHeight);
    	    	gc.fillRect(x, y, tileWidth, tileHeight);
    		}    	
    	}
    	
    	
    }
    
    @FXML
    void switchToWelcome(ActionEvent event) {
    	App.switchToWelcome();
    }

    @FXML
    void editTileAction(ActionEvent event) {
    	elevationSlider.setVisible(true);
    
    }
    
    @FXML 
    void showHeightAction(ActionEvent event) {
    	heightLabel.setVisible(true);
    	
    }
    
    @FXML
    void openFileAction(ActionEvent event) {
    	FileChooser openChooser = new FileChooser();
    	FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Terrain Map (*.terrainmap)", "*.terrainmap");
    	openChooser.getExtensionFilters().add(extFilter);
    	File inputFile = openChooser.showOpenDialog(App.getMainWindow());
    	if (inputFile != null) {
    		try {
    			TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
    			App.setTerrainMap(map); //Check if matches with tile array in terrain map
    		}
    		catch (FileNotFoundException ex) {
    			new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
    		}
    		catch (IOException ex) {
    			new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
    		}
    	}
    }
    

    @FXML
    void saveFileAsAction(ActionEvent event) {
    	

    }

    
    
}