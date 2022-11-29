package jaeger.terraineditor.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AboutScreenController {
	
	@FXML
    private Button exitButton;
	
	@FXML
    void exitAboutScreen(ActionEvent event) {
		exitButton.getScene().getWindow().hide();
    }
	
}
