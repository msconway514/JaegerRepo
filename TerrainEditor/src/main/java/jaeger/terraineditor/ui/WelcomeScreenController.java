package jaeger.terraineditor.ui;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WelcomeScreenController {
	
    @FXML
    private Button quitButton;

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
    
    @FXML
    void quit(ActionEvent event) {
    	Platform.exit();
    } 
}
