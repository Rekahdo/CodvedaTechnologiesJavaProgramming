package com.rekahdo.file_handling;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class FileHandling {

    private static void processFile(String readFile, String writeFile) throws FileNotFoundException {
        try(BufferedReader reader = new BufferedReader(new FileReader(readFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(writeFile))){

            ArrayList<String> lines = reader.lines().collect(Collectors.toCollection(ArrayList::new));

            long lineCount = lines.size();
            long wordCount = lines.stream().filter(line -> !line.isBlank())
                    .map(line -> line.trim().replaceAll("[^a-zA-Z0-9]+", " "))
                    .flatMap(line -> Arrays.stream(line.trim().split("[\\s|\\n]+")))
                    .count();

            writer.write(String.format("Line Count: %d\nWord Count: %d", lineCount, wordCount));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        processFile("src/main/java/com/rekahdo/file_handling/files/test.txt",
                "src/main/java/com/rekahdo/file_handling/files/output.txt");
    }

}
