package jaeger.terraineditor.datamodel;

import java.io.File;


public class OBJExporter {
	private static final int MIN_ELEVATION = 0;
	
	public static void main(String[] args) {
		TerrainMap map = new TerrainMap(2, 3);
		map.getTileAt(0, 0).setElevation(9);
		map.getTileAt(0, 1).setElevation(6);
		map.getTileAt(0, 2).setElevation(8);
		exportAsOBJ(map, new File("Test.obj"));
	}
	
	
	public static void exportAsOBJ(TerrainMap map, File file) {
		int vertNum = 1;
		int tileNum = 0;
		int collumnNum = 0;
		int rowNum = 0;
		for (int rowIndex = 0; rowIndex < map.getNumRows(); rowIndex++) {
			for (int colIndex = 0; colIndex < map.getNumColumns(); colIndex++) {
				int elevation = map.getTileAt(rowIndex, colIndex).getElevation();
				//Vertices 
				System.out.printf("%d v %d %d %d\n", vertNum, collumnNum, rowNum, elevation);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum, rowNum, MIN_ELEVATION);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum, rowNum+1, MIN_ELEVATION);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum, rowNum+1, elevation);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum+1, rowNum, elevation);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum+1, rowNum, MIN_ELEVATION);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum+1, rowNum+1, MIN_ELEVATION);
				System.out.printf("%d v %d %d %d\n", vertNum+1, collumnNum+1, rowNum+1, elevation);
				
				System.out.println();
				//Faces
				System.out.printf("f %d %d %d %d\n", 8*tileNum+4, 8*tileNum+3, 8*tileNum+2, 8*tileNum+1);
				System.out.printf("f %d %d %d %d\n", 8*tileNum+2, 8*tileNum+6, 8*tileNum+5, 8*tileNum+1);
				System.out.printf("f %d %d %d %d\n", 8*tileNum+3, 8*tileNum+7, 8*tileNum+6, 8*tileNum+2);
				System.out.printf("f %d %d %d %d\n", 8*tileNum+8, 8*tileNum+7, 8*tileNum+3, 8*tileNum+4);
				System.out.printf("f %d %d %d %d\n", 8*tileNum+5, 8*tileNum+8, 8*tileNum+4, 8*tileNum+1);
				System.out.printf("f %d %d %d %d\n", 8*tileNum+6, 8*tileNum+7, 8*tileNum+8, 8*tileNum+5);
				System.out.println();
				
				vertNum+=8;;	
				tileNum++;
				collumnNum++;
			}
			rowNum++;
		}

	}

}
