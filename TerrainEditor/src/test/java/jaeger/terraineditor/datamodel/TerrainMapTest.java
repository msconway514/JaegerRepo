package jaeger.terraineditor.datamodel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jaeger.terraineditor.datamodel.TerrainMap;
import jaeger.terraineditor.ui.App;

class TerrainMapTest {
	
	private TerrainMap makeSampleTerrainMap(){
		TerrainMap map = new TerrainMap(3, 3);
		map.getTileAt(0, 0).setElevation(30);
		map.getTileAt(0, 1).setElevation(5);
		map.getTileAt(0, 2).setElevation(45);
		map.getTileAt(1, 0).setElevation(20);
		map.getTileAt(1, 1).setElevation(10);
		map.getTileAt(1, 2).setElevation(40);
		map.getTileAt(2, 0).setElevation(25);
		map.getTileAt(2, 1).setElevation(15);
		map.getTileAt(2, 2).setElevation(35);
		return map;
	}

	@Test
	void testSmooth() {
		TerrainMap map = makeSampleTerrainMap();
		map.smooth();
		assertEquals(16, map.getTileAt(0, 0).getElevation());
		assertEquals(22, map.getTileAt(0, 1).getElevation());
		assertEquals(29, map.getTileAt(0, 2).getElevation());
		assertEquals(18, map.getTileAt(1, 0).getElevation());
		assertEquals(23, map.getTileAt(1, 1).getElevation());
		assertEquals(27, map.getTileAt(1, 2).getElevation());
		assertEquals(20, map.getTileAt(2, 0).getElevation());
		assertEquals(23, map.getTileAt(2, 1).getElevation());
		assertEquals(27, map.getTileAt(2, 2).getElevation());
		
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


