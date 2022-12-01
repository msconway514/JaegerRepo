package jaeger.terraineditor.ui;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;

public class WelcomeScreenController {
	
    @FXML
    private Button quitButton;

	@FXML
	private Button AboutButton;

	@FXML
	private Button TerrainBuilderButton;

	@FXML
	private ChoiceBox<Integer> colChoiceBox;

	@FXML
	private ChoiceBox<Integer> rowChoiceBox;

	@FXML
	public void initialize() {
		colChoiceBox.getItems().addAll(4, 5, 6, 7, 8, 9, 10, 11, 12);
		rowChoiceBox.getItems().addAll(4, 5, 6, 7, 8, 9, 10, 11, 12);
	}
	
	public int getNumCol() {
		return colChoiceBox.getValue();
	}
	
	public int getNumRows() {
		return rowChoiceBox.getValue();
	}
    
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
