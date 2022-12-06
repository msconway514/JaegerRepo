package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.TerrainMap;
import javafx.application.Application;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Sphere;
import javafx.stage.Stage;
/**
 * @author afsal villan
 * @version 1.0
 * @edit Logan Hansen
 * http://www.genuinecoder.com
 */

public class ThreeDimensionalViewController  {

private Stage threeDimensionalStage;
//	
//	public static void setThreeDimensionalStage(Stage threeDimensionalStage) {
//		setPram(threeDimensionalStage);
//	}
//	private void setPram(Stage threeDimensionalStage) {
//		this.threeDimensionalStage = threeDimensionalStage;
//	}

	public void veiw3d() {
		Sphere sphere = new Sphere(50);

		Group group = new Group();
		group.getChildren().add(sphere);

		Camera camera = new PerspectiveCamera();
		Scene scene = new Scene(group, threeDimensionalStage.getWidth(), threeDimensionalStage.getHeight());
		scene.setFill(Color.SILVER);
		scene.setCamera(camera);

		sphere.translateXProperty().set(threeDimensionalStage.getWidth() / 2);
		sphere.translateYProperty().set(threeDimensionalStage.getHeight() / 2);

		threeDimensionalStage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
			switch (event.getCode()) {
			case W:
				sphere.translateZProperty().set(sphere.getTranslateZ() + 100);
				break;
			case S:
				sphere.translateZProperty().set(sphere.getTranslateZ() - 100);
				break;
			}
		});


	}

}




