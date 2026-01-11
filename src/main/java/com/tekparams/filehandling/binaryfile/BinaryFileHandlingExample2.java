package com.tekparams.filehandling.binaryfile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryFileHandlingExample2 {
    FileOutputStream fos = null;

    public void writeDataToBinaryFile() throws IOException {
            fos = new FileOutputStream("src/test/resources/copy.jpg");
            fos.write(100);
            fos.close();
    }
    public void readBinaryFile() throws IOException {
        // Implementation for reading binary file can be added here
        FileInputStream fis = new FileInputStream("src/test/resources/copy.jpg");
        int data;
        while((data = fis.read()) != -1){
            System.out.print(data);
        }
        fis.close();
    }

    public static void main(String[] args) {
        BinaryFileHandlingExample2 example = new BinaryFileHandlingExample2();
        try {
            example.writeDataToBinaryFile();
            example.readBinaryFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
