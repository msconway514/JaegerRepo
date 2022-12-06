package jaeger.terraineditor.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

import jaeger.terraineditor.datamodel.TerrainMap;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static Stage mainWindow;
    private static TerrainMap terrainMap;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("WelcomeScreen"), 800, 700);
        stage.setScene(scene);
        stage.show();
        mainWindow = stage;
    }
    
	public static void switchToWelcome() {
        App.setRoot("WelcomeScreen");
	}
	
	public static void switchToAbout() {
        Stage instructions = new Stage();
		try {
			BorderPane root = (BorderPane) loadFXML("AboutScreen");
			Scene scene = new Scene(root, root.getPrefWidth(), root.getPrefHeight());
			instructions.setTitle("About Screen");
			instructions.setScene(scene);
			instructions.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void switchToThreeDimensional() {
		Stage threeDimensional = new Stage();
		try {
			BorderPane root = (BorderPane) loadFXML("ThreeDimensionalViewScreen");
			Scene scene = new Scene(root, root.getPrefWidth(), root.getPrefHeight());
			threeDimensional.setTitle("3D View Screen");
			threeDimensional.setScene(scene);
			threeDimensional.show();
			//ThreeDimensionalViewController.setThreeDimensionalStage(threeDimensional);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void switchToTemplates() {
		Stage templates = new Stage();
		try {
			BorderPane root = (BorderPane) loadFXML("TemplateScreen");
			Scene scene = new Scene(root, root.getPrefWidth(), root.getPrefHeight());
			templates.setTitle("Template Screen");
			templates.setScene(scene);
			templates.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void switchToTileEditor() {
        App.setRoot("TileEditorScreen");		
	}

    static void setRoot(String fxml) {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) {
    	try {
    		FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
    		return fxmlLoader.load();
    	} catch (IOException ex) {
    		throw new RuntimeException(ex);
    	}
    }
    
    public static void main(String[] args) {
        launch();
    }
    
    public static Stage getMainWindow() {
    	return mainWindow;
    }

	public static TerrainMap getTerrainMap() {
		return terrainMap;
	}

	public static void setTerrainMap(TerrainMap map) {
		App.terrainMap = map;
	}

	public static void switchToAlternate() {
		App.setRoot("alternateViewScreen");	
	}
	
	public State createMemento() {
		return new State();
	}
	
//	public void restoreState(State terrainmapState) {
//		terrainmapState.restore();
//		drawGridOnCanvas();
//	}

	public class State{
		private TerrainMap map;
		
		public State() {
			map = (TerrainMap) App.terrainMap.clone();
		}
		
		public void restore() {
			App.this.terrainMap = (TerrainMap) terrainMap.clone();
		}
	}

}