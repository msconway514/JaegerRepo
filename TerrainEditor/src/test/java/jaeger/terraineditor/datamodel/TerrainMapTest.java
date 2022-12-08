package jaeger.terraineditor.datamodel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.ui.App;

class TerrainMapTest {
	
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
	void testSmooth() {
		TerrainMap map = makeSampleTerrainMap();
		map.smooth();
	}
	
	@Test
	void testResize() {
		TerrainMap map = makeSampleTerrainMap();
		map.resize(10, 10);
		assertEquals(10, map.getNumRows());
		assertEquals(10, map.getNumColumns());
	}
	
	@Test
	void testClone() {
		
	}
	
	@Test
	void testTileClone() {
		
	}

}
