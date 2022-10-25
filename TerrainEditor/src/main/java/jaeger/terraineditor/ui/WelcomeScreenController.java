package jaeger.terraineditor.ui;

import java.io.IOException;
import javafx.fxml.FXML;

public class WelcomeScreenController {

    @FXML
    private void switchToTileEditor() throws IOException {
        App.switchToTileEditor();
    }
}
