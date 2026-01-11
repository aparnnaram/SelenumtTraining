package com.tekparams.filehandling.binaryfile;

import java.io.FileOutputStream;

public class BinaryFileHandlingExample1 {
    FileOutputStream fos = null;

    public void writeDataToBinaryFile(){
        try{
            fos = new FileOutputStream("src/test/resources/employee.dat");
            String employeeData = "101, John Doe, 75000.00\n" +
                    "102, Jane Smith, 85000.00\n" +
                    "103, Mike Johnson, 95000.00\n";
            byte[] byteArray = employeeData.getBytes();
            fos.write(byteArray);
            System.out.println("Data written to binary file successfully.");
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                if(fos != null){
                    fos.close();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        BinaryFileHandlingExample1 example = new BinaryFileHandlingExample1();
        example.writeDataToBinaryFile();
    }
}
