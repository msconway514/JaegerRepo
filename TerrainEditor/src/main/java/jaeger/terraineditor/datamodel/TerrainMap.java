package jaeger.terraineditor.datamodel;

public class TerrainMap {
	public final int DEFAULT_ELEVATION = 150;

	//private double tileSize; // for real world printing???
	private int canvasBoxLength;
	
	private Tile[][] tileArray;

	public TerrainMap(int canvasBoxLength) {
		this.canvasBoxLength= canvasBoxLength;

		this.tileArray = new Tile[canvasBoxLength][canvasBoxLength]; 
		fillArrayWithBlankTiles();		
	}

	private void fillArrayWithBlankTiles() {
		for (int rowIndex = 0; rowIndex < tileArray.length; rowIndex++) {
			for(int columnIndex = 0; columnIndex < tileArray[rowIndex].length; columnIndex++) {
				tileArray[rowIndex][columnIndex] = new Tile(rowIndex, columnIndex, DEFAULT_ELEVATION);
			}
		}		
	}
	

	public int getCanvasBoxLength() {
		return canvasBoxLength;
	}

	public Tile getTileAt(int row, int column) {
		return tileArray[row][column];
	}
	
	public Tile[][] getTileArray(){
		return tileArray;
	}

}
