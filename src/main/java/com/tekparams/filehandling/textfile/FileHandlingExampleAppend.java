package com.tekparams.filehandling.textfile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingExampleAppend {
    // Append content to a file
    File file = new File("src/test/resources/example1.txt");
    FileWriter fileWriter;
    FileHandlingExample fileHandlingExample = new FileHandlingExample();
    public void appendContentToFile(){
        try{
            fileWriter = new FileWriter(file, true); // 'true' for append mode
            fileWriter.write("\nThis content is appended to the existing file.");
            fileWriter.close();
            System.out.println("Content appended successfully.");
        }catch (IOException e){
            System.out.println("An error occurred while appending to the file: " + e.getMessage());
        }
    }

    public void readContentFromFile(){
        fileHandlingExample.readContentFromFile();
    }

    public static void main(String[] args) {
        FileHandlingExampleAppend fileHandlingExampleAppend = new FileHandlingExampleAppend();
        fileHandlingExampleAppend.appendContentToFile();
        fileHandlingExampleAppend.readContentFromFile();
    }

}
