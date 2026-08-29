package com.ecommerce.qa.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Utility for reading test data from JSON files.
 * Supports reading JSON arrays as List of Maps, which integrates
 * seamlessly with TestNG DataProvider.
 */
public class JsonDataReader {

    private static final Logger logger = LoggerFactory.getLogger(JsonDataReader.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Reads a JSON file and returns data as a List of Maps.
     * Each map represents one test data row.
     *
     * @param filePath path to the JSON file
     * @return list of data maps
     */
    public static List<Map<String, String>> readJsonData(String filePath) {
        try {
            List<Map<String, String>> data = objectMapper.readValue(
                    new File(filePath),
                    new TypeReference<List<Map<String, String>>>() {}
            );
            logger.info("Loaded {} test data records from {}", data.size(), filePath);
            return data;
        } catch (IOException e) {
            logger.error("Failed to read JSON data from: {}", filePath, e);
            throw new RuntimeException("Failed to read test data from: " + filePath, e);
        }
    }

    /**
     * Converts JSON data to a 2D Object array for TestNG DataProvider.
     * Each row contains a single Map with all key-value pairs for that test case.
     *
     * @param filePath path to the JSON file
     * @return 2D Object array suitable for TestNG DataProvider
     */
    public static Object[][] getTestData(String filePath) {
        List<Map<String, String>> data = readJsonData(filePath);
        Object[][] testData = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            testData[i][0] = data.get(i);
        }
        return testData;
    }
}
