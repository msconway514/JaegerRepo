package jaeger.terraineditor.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.File;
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
    
    /**
     * Switches the UI view to the welcome screen
     */
	public static void switchToWelcome() {
        App.setRoot("WelcomeScreen");
	}
	
	/**
	 * Switches the UI view to the about screen
	 */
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
	
	/**
	 * Switches the UI build the the three dimensional view screen
	 */
	public static void switchToThreeDimensional() {
		Stage threeDimensional = new Stage();
		try {
			BorderPane root = (BorderPane) loadFXML("ThreeDimensionalViewScreen");
			Scene scene = new Scene(root, root.getPrefWidth(), root.getPrefHeight());
			threeDimensional.setTitle("3D View Screen");
			ThreeDimensionalViewController threeDimensionalViewController = new ThreeDimensionalViewController();
			threeDimensionalViewController.start(threeDimensional);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Switches the view to the pre-saved templates
	 */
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
	
	/**
	 * Switches the UI to the tile editor screen
	 */
	public static void switchToTileEditor() {
        App.setRoot("TileEditorScreen");		
	}

	/**
	 * Sets the root for the scene to the fxml
	 * @param fxml - the fxml root that needs to be set
	 */
    static void setRoot(String fxml) {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Returns the loaded fxml file from the String passed in
     * @param fxml - the String of the file to be loaded
     * @return Parent - the loaded fxml file
     */
    private static Parent loadFXML(String fxml) {
    	try {
    		FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
    		return fxmlLoader.load();
    	} catch (IOException ex) {
    		throw new RuntimeException(ex);
    	}
    }
    
    /**
     * Launches the program
     * @param args
     */
    public static void main(String[] args) {

        launch();
    }
    
    /**
     * Gets the main window
     * @return Stage - the main window
     */
    public static Stage getMainWindow() {
    	return mainWindow;
    }

    /**
     * Gets the terrain map
     * @return TerrainMap - the terrain map
     */
	public static TerrainMap getTerrainMap() {
		return terrainMap;
	}

	/**
	 * Sets the terrain map
	 * @param map - the terrain map app will be using
	 */
	public static void setTerrainMap(TerrainMap map) {
		App.terrainMap = map;
	}

	/**
	 * Switches the UI to the alternate view screen
	 */
	public static void switchToAlternate() {
		App.setRoot("alternateViewScreen");	
	}
	
	/**
	 * returns the most recent action
	 * @return the state of the map
	 */
	public State createMemento() {
		return new State();
	}
	
	/**
	 * Creates the state of the most recent action
	 * @author team Jaeger
	 *
	 */
	public class State{
		private TerrainMap map;
		
		/**
		 * initializes the state
		 */
		public State() {
			map = (TerrainMap) App.terrainMap.clone();
		}
		
		/**
		 * restores the most recent action
		 */
		public void restore() {
			App.this.terrainMap = (TerrainMap) terrainMap.clone();
		}
	}

}