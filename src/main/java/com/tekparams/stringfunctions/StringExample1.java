package com.tekparams.stringfunctions;

public class StringExample1 {
    String name = "Tekparams";
    String oldName    = name;

    public void printStringValue(){
        System.out.println("The string value is: "+name);
    }
    public void changeStringValue(){
        name = "Tekparams Solutions";
    }
    public void printOldStringValue(){
        System.out.println("The old string value is: "+oldName);
    }

    public static void main(String[] args) {
        StringExample1 stringExample1 = new StringExample1();
        stringExample1.printStringValue();
        stringExample1.changeStringValue();
        stringExample1.printStringValue();
        stringExample1.printOldStringValue();
    }
}
