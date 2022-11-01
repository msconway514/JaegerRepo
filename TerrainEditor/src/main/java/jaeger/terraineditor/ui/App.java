package jaeger.terraineditor.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static Stage mainWindow;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("WelcomeScreen"), 640, 480);
        stage.setScene(scene);
        stage.show();
        mainWindow = stage;
    }
    
	public static void switchToWelcome() {
        App.setRoot("WelcomeScreen");		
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


}