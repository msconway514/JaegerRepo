package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.Tile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.paint.Color;

public class TileEditorController {

    @FXML
    private ToggleGroup ToolButtonGroup;

    @FXML
    private Slider elevationSlider;

    @FXML
    private Button secondaryButton;

    @FXML
    private Canvas tileGridCanvas;
    
    @FXML 
    private Label heightLabel;

    @FXML 
    private void initialize() {
    	TerrainMap map = new TerrainMap(4, 6);
    	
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
    			
    	    	gc.setStroke(Color.BLUE);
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
}