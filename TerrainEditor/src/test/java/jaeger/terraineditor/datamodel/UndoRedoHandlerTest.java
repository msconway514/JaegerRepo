package jaeger.terraineditor.datamodel;

import static org.junit.jupiter.api.Assertions.*;
import jaeger.terraineditor.datamodel.UndoRedoHandler;
import org.junit.jupiter.api.Test;

class UndoRedoHandlerTest {
	
	private TerrainMap makeSampleTerrainMap(){
		TerrainMap map = new TerrainMap(3, 3);
		map.getTileAt(1, 0).setElevation(5);
		map.getTileAt(1, 1).setElevation(10);
		map.getTileAt(1, 2).setElevation(15);
		map.getTileAt(0, 1).setElevation(20);
		map.getTileAt(0, 2).setElevation(25);
		map.getTileAt(0, 0).setElevation(30);
		map.getTileAt(2, 2).setElevation(35);
		map.getTileAt(2, 1).setElevation(40);
		map.getTileAt(2, 0).setElevation(45);
		return map;
	}

	@Test
	void undoTest() {
		TerrainMap map = makeSampleTerrainMap();
		map.getTileAt(0, 0).setElevation(50);
		
	}
	
	@Test
	void redoTest() {
		fail("Not yet implemented");
	}
	

}
