package com.tekparams.stringfunctions;

public class StringFunctions1 {
    String name = "Tekparams";
    public char findIndex(int a){
        char ch =name.charAt(a);
        System.out.println("Character at index : "+ch);
        return ch;
    }
    public void findLength(String str){
        int length = str.length();
        System.out.println("Length of string is : "+length);
    }

    public void compareTwoStringValues(){
        String str1 = "Tekparams";
        String str2 = "tekparams";
        boolean blnResult = str1.equalsIgnoreCase(str2);
        if(blnResult==true){
            System.out.println("Both strings are equal");
        }else{
            System.out.println("Both strings are not equal");
        }
    }
    public void compareToExample(String str1, String str2){
        int result = str1.compareTo(str2);
        if(result==0){
            System.out.println("Both strings are equal");
        }else if(result<0){
            System.out.println(str1+" is less than "+str2);
        }
    }
    public void searchStringExample(){
        String str1 = "Welcome to Tekparams Training";
        boolean blnResult = str1.contains("Tekparams");
        System.out.println("Search result is : "+blnResult);
    }
    public void findIndexOf(){
        System.out.println("banana".indexOf("a"));
    }
    public void findLastIndexOf(){
        System.out.println("banana".lastIndexOf("a")); // 5
    }
    public void findSubstring(){
        String s = "Automation";
        System.out.println(s.substring(0, 4));
    }
    public void immutableExample(){
        String s = "Java";

        String s1 = s.concat(" Selenium");
        System.out.println(s); // Java (unchanged)
        System.out.println(s1); // Java (unchanged)
    }
    public void concatanationExample(){
        System.out.println("Hello ".concat("Java"));
    }

    public static void main(String[] args) {
        StringFunctions1 sf1 = new StringFunctions1();
        char ch = sf1.findIndex(5);
        System.out.println("Returned character: "+ch);
        sf1.findLength("Tekparams Training");
        sf1.compareTwoStringValues();
        sf1.compareToExample("Java","Java");
        sf1.searchStringExample();
        sf1.findIndexOf();
        sf1.findLastIndexOf();
        sf1.findSubstring();
        sf1.immutableExample();
        sf1.concatanationExample();
    }
}
