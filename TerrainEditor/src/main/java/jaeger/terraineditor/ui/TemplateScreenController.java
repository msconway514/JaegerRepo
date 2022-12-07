package jaeger.terraineditor.ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.TerrainMapIO;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;

public class TemplateScreenController {
	@FXML
	private Button openCastleButton;

	@FXML
	private Button openMazeButton;

	@FXML
	private Button openPyramidButton;
	
	@FXML
    private Button exitButton;


	@FXML
	void openCastleAction(ActionEvent event) {
		File inputFile = new File(App.class.getResource("castleMap.terrainmap").getFile());
		if (inputFile != null) {
			try {
				TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
				App.setTerrainMap(map);
				App.switchToTileEditor();
				openCastleButton.getScene().getWindow().hide();
			} catch (FileNotFoundException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			}
		}
	}

	@FXML
	void openMazeAction(ActionEvent event) {
		File inputFile = new File(App.class.getResource("mazeMap.terrainmap").getFile());
		if (inputFile != null) {
			try {
				TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
				App.setTerrainMap(map);
				App.switchToTileEditor();
				openMazeButton.getScene().getWindow().hide();
			} catch (FileNotFoundException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			}
		}
	}

	@FXML
	void openPyramidAction(ActionEvent event) {
		File inputFile = new File(App.class.getResource("pyramidMap.terrainmap").getFile());
		if (inputFile != null) {
			try {
				TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
				App.setTerrainMap(map);
				App.switchToTileEditor();
				openPyramidButton.getScene().getWindow().hide();
			} catch (FileNotFoundException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			}
		}
	}
	
	@FXML
    void exitButtonAction(ActionEvent event) {
		exitButton.getScene().getWindow().hide();
    }

}
