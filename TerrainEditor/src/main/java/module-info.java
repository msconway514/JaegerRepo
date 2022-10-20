module jaeger.terraineditor {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens jaeger.terraineditor.ui to javafx.fxml;
    opens jaeger.terraineditor.datamodel to com.google.gson;
    exports jaeger.terraineditor.ui;
}
