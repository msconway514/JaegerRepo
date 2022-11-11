package jaeger.terraineditor.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WelcomeScreenController {

	@FXML
    private Button About;
	
	@FXML
    private Button TerrainBuilder;
    
    @FXML
    void switchToAbout(ActionEvent event) {
    	App.switchToAbout();
    }
    
    @FXML
    void switchToTileEditor(ActionEvent event) {
    	App.switchToTileEditor();
    }

}
