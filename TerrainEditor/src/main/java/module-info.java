module jaeger.terraineditor {
    requires javafx.controls;
    requires javafx.fxml;

    opens jaeger.terraineditor to javafx.fxml;
    exports jaeger.terraineditor;
}
