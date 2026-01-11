package com.tekparams.filehandling.modernapproach;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandlingModernApproach1 {
    public void writeToFile() {
        try {
            Files.writeString(Path.of("src/test/resources/example3.txt"),"Hello, Tekparams Students!");
            System.out.println("File written successfully.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
    public void readFromFile() {
        try {
            String content = Files.readString(Path.of("src/test/resources/example3.txt"));
            System.out.println("File content: " + content);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        FileHandlingModernApproach1 fileHandler = new FileHandlingModernApproach1();
        fileHandler.writeToFile();
        fileHandler.readFromFile();
    }
}
