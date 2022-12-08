package jaeger.terraineditor.datamodel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UndoRedoHandlerTest {
	
	private TerrainMap makeSampleTerrainMap(){
		TerrainMap map = new TerrainMap(3, 3);
		map.getTileAt(1, 2).setElevation(5);
		return map;
	}

	@Test
	void undoTest() {
		fail("Not yet implemented");
	}
	
	@Test
	void redoTest() {
		fail("Not yet implemented");
	}
	

}
