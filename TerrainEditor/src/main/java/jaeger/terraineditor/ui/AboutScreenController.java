package jaeger.terraineditor.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AboutScreenController {
	
	@FXML
    private Button welcomeScreen;
	
	@FXML
    void switchToWelcome(ActionEvent event) {
    	App.switchToWelcome();
    }
	
}
