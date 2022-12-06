package jaeger.terraineditor.ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.datamodel.TerrainMapIO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;

public class TemplateScreenController {
	@FXML
	private Button openCastleButton;

	@FXML
	private Button openMazeButton;

	@FXML
	private Button openPyramidButton;

	@FXML
	void openCastleAction(ActionEvent event) {

	}

	@FXML
	void openMazeAction(ActionEvent event) {

	}

	@FXML
	void openPyramidAction(ActionEvent event) {
		ClassLoader classLoader = getClass().getClassLoader();
		File inputFile = new File(classLoader.getResource("pyramidMap.terrainmap").getFile());
		if (inputFile != null) {
			try {
				TerrainMap map = TerrainMapIO.loadTerrainMapCollectionFromJSONFile(inputFile);
				App.switchToTileEditor();
				App.setTerrainMap(map);
				//TileEditorController.drawGridOnCanvas();
			} catch (FileNotFoundException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			} catch (IOException ex) {
				new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
			}
		}
	}

}
