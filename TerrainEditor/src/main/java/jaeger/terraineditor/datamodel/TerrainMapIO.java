package jaeger.terraineditor.datamodel;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class TerrainMapIO {
	
	/**
	 * Saves the terrainMap as a JSON file
	 * @param map- the map to save
	 * @param outputFile- the file to save the map to
	 * @throws IOException
	 */
	public static void saveTerrainMapAsJSONFile(TerrainMap map, File outputFile) throws IOException {
		Gson gson = new GsonBuilder().create();
		FileWriter writer = new FileWriter(outputFile);
		gson.toJson(map, writer);
		writer.close();
	}
	
	/**
	 * Loads a terrainMap from a JSON file
	 * @param inputFile- the file to load from
	 * @return the terrainMap that was saved
	 * @throws IOException
	 */
	public static TerrainMap loadTerrainMapCollectionFromJSONFile(File inputFile) throws IOException {
		Gson gson = new Gson();
		FileReader reader = new FileReader(inputFile);
		TerrainMap map = gson.fromJson(reader, TerrainMap.class);
		reader.close();
		return map;
	}
}
