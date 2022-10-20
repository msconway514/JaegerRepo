package jaeger.terraineditor.ui;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
public class MenuScreen { 
	@FXML private Button heightMapButton; 
	

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML
    private void handleHeightMapButton() { 
    }
    
    }

