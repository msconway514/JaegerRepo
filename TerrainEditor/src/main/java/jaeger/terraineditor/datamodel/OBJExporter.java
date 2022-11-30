package jaeger.terraineditor.datamodel;

import java.io.File;

public class OBJExporter {
	public static void exportAsOBJ(TerrainMap map, File file) {
		int vertNum = 0;
		int tileNum = 0;
		for (int rowIndex = 0; rowIndex < map.getNumRows(); rowIndex++) {
			for (int colIndex = 0; colIndex < map.getNumColumns(); colIndex++) {
				tileNum += 1;
				int elevation = map.getTileAt(rowIndex, colIndex).getElevation();
				for(int i = 0; i < 8; i++) {
					vertNum += 1;
					
					//System.out.printf("%d v %d %d"vertNum, tileNum, elevation);
					
				}
					
			}
		}

	}

}
