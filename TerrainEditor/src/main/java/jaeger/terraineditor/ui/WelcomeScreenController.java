package jaeger.terraineditor.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WelcomeScreenController {

	@FXML
    private Button AboutButton;
	
	@FXML
    private Button TerrainBuilderButton;
    
    @FXML
    void switchToAbout(ActionEvent event) {
    	App.switchToAbout();
    }
    
    @FXML
    void switchToTileEditor(ActionEvent event) {
    	App.switchToTileEditor();
    }

}
