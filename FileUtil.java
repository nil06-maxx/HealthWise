package util;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    private static final String BASE_PATH = "data/";

    static {
        // Create folder automatically if it doesn't exist
        File dir = new File(BASE_PATH);
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    // Write list of strings to file
    public static void writeToFile(String fileName, ArrayList<String> data) {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(BASE_PATH + fileName))) {

            for (String line : data) {
                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Read file into list of strings
    public static ArrayList<String> readFromFile(String fileName) {

        ArrayList<String> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(BASE_PATH + fileName))) {

            String line;
            while ((line = br.readLine()) != null) {
                data.add(line);
            }

        } catch (IOException e) {
            System.out.println("File not found (first run): " + fileName);
        }

        return data;
    }
}