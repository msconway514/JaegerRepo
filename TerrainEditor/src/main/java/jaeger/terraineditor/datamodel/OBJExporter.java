package jaeger.terraineditor.datamodel;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;


public class OBJExporter {
	public static final double BASE_THICKNESS_IN_MM = 5;
	public static final double SQUARE_SIZE_IN_MM = 30;
	public static final double MAX_ELEVATION_IN_MM = 60;
	
	public static void main(String[] args) throws IOException {
		TerrainMap map = new TerrainMap(2, 3);
		map.getTileAt(0, 0).setElevation(9);
		map.getTileAt(0, 1).setElevation(6);
		map.getTileAt(0, 2).setElevation(8);
		exportAsOBJ(map, new File("Test.obj"));
	}
	
	/**
	 * Exports the terrainMap as an obj file 
	 * @param map- the terrainMap to export 
	 * @param file- the file to export the obj to 
	 * @throws IOException
	 */
	public static void exportAsOBJ(TerrainMap map, File file) throws IOException {
		PrintWriter writer;
		try {
			writer = new PrintWriter(file);
			int tileNum = 0;
			int rowNum = 0;
			for (int rowIndex = 0; rowIndex < map.getNumRows(); rowIndex++) {
				int collumnNum = 0;
				for (int colIndex = 0; colIndex < map.getNumColumns(); colIndex++) {
					int elevation = (map.getTileAt(rowIndex, colIndex).getElevation());
		
					//Vertices 
					double leftX = collumnNum * SQUARE_SIZE_IN_MM;
					double rightX = (collumnNum+1) * SQUARE_SIZE_IN_MM; 
					double topY = rowNum * SQUARE_SIZE_IN_MM;
					double bottomY = (rowNum + 1) * SQUARE_SIZE_IN_MM;
					double elevationInMM = ((double) elevation / TerrainMap.MAX_ELEVATION) * MAX_ELEVATION_IN_MM;
					double topZ = BASE_THICKNESS_IN_MM + elevationInMM;
					double bottomZ = 0;
					writer.printf("v %f %f %f\n", leftX, topY, topZ);
					writer.printf("v %f %f %f\n", leftX, topY, bottomZ);
					writer.printf("v %f %f %f\n", leftX, bottomY, bottomZ);
					writer.printf("v %f %f %f\n", leftX, bottomY, topZ);
					writer.printf("v %f %f %f\n", rightX, topY, topZ);
					writer.printf("v %f %f %f\n", rightX, topY, bottomZ);
					writer.printf("v %f %f %f\n", rightX, bottomY, bottomZ);
					writer.printf("v %f %f %f\n", rightX, bottomY, topZ);
					
					//Faces
					writer.printf("f %d %d %d %d\n", 8*tileNum+4, 8*tileNum+3, 8*tileNum+2, 8*tileNum+1);
					writer.printf("f %d %d %d %d\n", 8*tileNum+2, 8*tileNum+6, 8*tileNum+5, 8*tileNum+1);
					writer.printf("f %d %d %d %d\n", 8*tileNum+3, 8*tileNum+7, 8*tileNum+6, 8*tileNum+2);
					writer.printf("f %d %d %d %d\n", 8*tileNum+8, 8*tileNum+7, 8*tileNum+3, 8*tileNum+4);
					writer.printf("f %d %d %d %d\n", 8*tileNum+5, 8*tileNum+8, 8*tileNum+4, 8*tileNum+1);
					writer.printf("f %d %d %d %d\n", 8*tileNum+6, 8*tileNum+7, 8*tileNum+8, 8*tileNum+5);
						
					tileNum++;
					collumnNum++;
				}
				rowNum++;
			}
			writer.close();
		} catch (IOException e) {
			new Alert(AlertType.ERROR, "The file you tried to open could not be found.").showAndWait();
		}
	}

}
