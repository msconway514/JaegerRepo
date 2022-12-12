package jaeger.terraineditor.ui;

import jaeger.terraineditor.datamodel.TerrainMap;
import javafx.application.Application;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Transform;
import javafx.stage.Stage;

/**
 * @author afsal villan
 * @version 1.0 http://www.genuinecoder.com
 * @adopted by Logan Hansen
 * 
 */
public class ThreeDimensionalViewController extends Application {

	private static final float WIDTH = 1000;
	private static final float HEIGHT = 700;
	public static final double BASE_THICKNESS_IN_MM = 5;
	// public static final double SQUARE_SIZE_IN_MM = 30;
	// public static final double MAX_ELEVATION_IN_MM = 60;

	private double anchorX, anchorY;
	private double anchorAngleX = 0;
	private double anchorAngleY = 0;
	private final DoubleProperty angleX = new SimpleDoubleProperty(0);
	private final DoubleProperty angleY = new SimpleDoubleProperty(0);

	/**
	 * creates the group of 3d boxes and adjust the camera to a calculated position
	 */
	@Override
	public void start(Stage primaryStage) {

		SmartGroup group = new SmartGroup();

		TerrainMap map = App.getTerrainMap();

		double biggerDimension = Math.max(map.getNumRows(), map.getNumColumns());
		double squareSizeInMM = 1000 / biggerDimension;
		double maxElevationInMM = squareSizeInMM * 2;
		double baseThicknessInMM = squareSizeInMM / 6;

		for (int rowIndex = 0; rowIndex < map.getNumRows(); rowIndex++) {
			for (int colIndex = 0; colIndex < map.getNumColumns(); colIndex++) {
				int elevation = (map.getTileAt(rowIndex, colIndex).getElevation());
				double elevationInMM = (((double) elevation / TerrainMap.MAX_ELEVATION) * maxElevationInMM)
						+ baseThicknessInMM;
				Box box = new Box(squareSizeInMM, squareSizeInMM, elevationInMM); // size
				box.translateXProperty().set(squareSizeInMM * colIndex - (map.getNumColumns() / 2) * squareSizeInMM);
				box.translateYProperty().set(squareSizeInMM * rowIndex - (map.getNumRows() / 2) * squareSizeInMM);
				box.translateZProperty().set(-1 * (elevationInMM - (elevationInMM / 2)));
				group.getChildren().add(box);
			}
		}
		Camera camera = new PerspectiveCamera();
		Scene scene = new Scene(group, WIDTH, HEIGHT, true);
		scene.setFill(Color.SILVER);
		scene.setCamera(camera);

		group.translateXProperty().set(WIDTH / 2);
		group.translateYProperty().set(HEIGHT / 2);
		group.translateZProperty().set(1000);

		initMouseControl(group, scene, primaryStage);

		primaryStage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
			switch (event.getCode()) {
			case W:
				group.translateZProperty().set(group.getTranslateZ() + 100);
				break;
			case S:
				group.translateZProperty().set(group.getTranslateZ() - 100);
				break;
			case Q:
				group.rotateByX(10);
				break;
			case E:
				group.rotateByX(-10);
				break;
			case NUMPAD6:
				group.rotateByY(10);
				break;
			case NUMPAD4:
				group.rotateByY(-10);
				break;
			}
		});

		primaryStage.setScene(scene);
		primaryStage.show();
	}

	/**
	 * gets the mouse events and rotates the group of 3d objects
	 * 
	 * @param group
	 * @param scene
	 * @param stage
	 */
	private void initMouseControl(SmartGroup group, Scene scene, Stage stage) {
		Rotate xRotate;
		Rotate yRotate;
		group.getTransforms().addAll(xRotate = new Rotate(0, Rotate.X_AXIS), yRotate = new Rotate(0, Rotate.Y_AXIS));
		xRotate.angleProperty().bind(angleX);
		yRotate.angleProperty().bind(angleY);

		scene.setOnMousePressed(event -> {
			anchorX = event.getSceneX();
			anchorY = event.getSceneY();
			anchorAngleX = angleX.get();
			anchorAngleY = angleY.get();
		});

		scene.setOnMouseDragged(event -> {
			angleX.set(anchorAngleX - (anchorY - event.getSceneY()));
			angleY.set(anchorAngleY + anchorX - event.getSceneX());
		});

		stage.addEventHandler(ScrollEvent.SCROLL, event -> {
			double delta = event.getDeltaY();
			group.translateZProperty().set(group.getTranslateZ() + delta);
		});
	}

	class SmartGroup extends Group {
		Rotate r;
		Transform t = new Rotate();

		/**
		 * rotates the group along the X axis based on the keyboard or mouse angle input
		 * 
		 * @param ang
		 */
		void rotateByX(int ang) {
			r = new Rotate(ang, Rotate.X_AXIS);
			t = t.createConcatenation(r);
			this.getTransforms().clear();
			this.getTransforms().addAll(t);
		}

		/**
		 * rotates the group along the Y axis based on the keyboard or mouse angle input
		 * 
		 * @param ang
		 */
		void rotateByY(int ang) {
			r = new Rotate(ang, Rotate.Y_AXIS);
			t = t.createConcatenation(r);
			this.getTransforms().clear();
			this.getTransforms().addAll(t);
		}
	}
}
