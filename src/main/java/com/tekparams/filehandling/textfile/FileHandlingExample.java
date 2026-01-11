package com.tekparams.filehandling.textfile;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.*;

public class FileHandlingExample {
    File file = new File("src/test/resources/example1.txt");
    FileWriter fileWriter;
    public void checkFileExists(){
        if(file.exists()){
            System.out.println("The file exists at the specified location.");
        }else{
            System.out.println("The file does not exist at the specified location.");
        }
    }
    public void createNewFile(){
        try{
            if(file.createNewFile()){
                fileWriter = new FileWriter(file);
                fileWriter.write("This is an example file created for file handling in Java.");
                fileWriter.close();
                System.out.println("File created successfully.");
            }else{
                fileWriter = new FileWriter(file);
                fileWriter.write("This is an example file created for file handling in Java.");
                fileWriter.close();
                System.out.println("File already exists.");
            }
        }catch (IOException e){
            System.out.println("An error occurred while creating the file: " + e.getMessage());
        }
    }
    public void readContentFromFile(){
        // Implementation for reading content from the file
        try{
            FileReader fileReader = new FileReader(file);
            int character;
            while((character = fileReader.read()) != -1){
                System.out.print((char) character);
            }
            fileReader.close();

        } catch (FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e){
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        FileHandlingExample fileHandlingExample = new FileHandlingExample();
        fileHandlingExample.createNewFile();
        fileHandlingExample.checkFileExists();
        fileHandlingExample.readContentFromFile();
    }
}
