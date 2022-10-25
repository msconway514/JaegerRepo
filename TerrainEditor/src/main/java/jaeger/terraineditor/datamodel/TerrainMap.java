package jaeger.terraineditor.datamodel;

import javafx.scene.layout.GridPane;

public class TerrainMap {
	private int gridLength;
	private int gridWidth;
	private int rowLength;
	private int columnLength;
	private Tile[][] tileArray;

	public TerrainMap() {
		gridLength = 300;
		gridWidth = 300;
		rowLength= 20;
		columnLength = 20;
		Tile[][] tileArray= new Tile[rowLength][columnLength]; 
	}

	public void generateGrid() {
		GridPane tileGrid = new GridPane();
		tileGrid.setPrefSize(gridWidth, gridLength);
	}

//	public Tile[][] getArray() {
//		for(int rowIndex = 0; rowIndex < tileArray.length; rowIndex++) {
//			for(int columnIndex = 0; columnIndex < tileArray[rowIndex].length; columnIndex++) {
//				
//				
//			}
//			
//		}
		
//	}
}
