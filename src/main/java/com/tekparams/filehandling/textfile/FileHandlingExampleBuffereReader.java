package com.tekparams.filehandling.textfile;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileHandlingExampleBuffereReader {
    BufferedReader br = null;
    public void readContentFromFile(){
        try{
            br = new BufferedReader(new FileReader("src/test/resources/example1.txt"));
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        } catch (Exception e){
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }finally {
            try{
                if(br != null){
                    br.close();
                }
            }catch (Exception e){
                System.out.println("An error occurred while closing the BufferedReader: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        FileHandlingExampleBuffereReader fileHandlingExampleBuffereReader = new FileHandlingExampleBuffereReader();
        fileHandlingExampleBuffereReader.readContentFromFile();
    }

}
