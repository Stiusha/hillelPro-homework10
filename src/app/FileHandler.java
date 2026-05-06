package app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.stream.Collectors;

public class FileHandler {

    public void writeFile(String filePath, String fileContent) {
        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write(fileContent);
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file by path: " + filePath, e);
        }
    }


    public String readFileUsingFR(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            int sym;
            StringBuilder stringBuilder = new StringBuilder();
            while ((sym = reader.read()) != -1) {
                stringBuilder.append((char) sym);
            }
            return stringBuilder.toString();
        } catch (IOException e) {
            throw new RuntimeException("Error reading file by path: " + filePath, e);
        }
    }

    public String readFileUsingBR(String filePath) {
        try (FileReader fileReader = new FileReader(filePath);
             BufferedReader reader = new BufferedReader(fileReader)) {
            return reader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Error reading file by path: " + filePath, e);
        }
    }
}
