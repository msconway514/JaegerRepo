package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.TerrainMap;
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
    private Button templateButton;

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
		colChoiceBox.setValue(5);
		rowChoiceBox.setValue(5);
	}
    
    @FXML
    void switchToAbout(ActionEvent event) {
    	App.switchToAbout();
    }

    @FXML
    void switchToTemplates(ActionEvent event) {
    	App.switchToTemplates();
    }
    
    @FXML
    void switchToTileEditor(ActionEvent event) {
    	App.setTerrainMap(new TerrainMap(rowChoiceBox.getValue(), colChoiceBox.getValue()));
    	App.switchToTileEditor();
    }
    
    @FXML
    void quit(ActionEvent event) {
    	Platform.exit();
    } 
    
    
}
