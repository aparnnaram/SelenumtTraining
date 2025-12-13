package com.tekparams.datatypesandvariables;

public class TypesOfVariablesExamples {

    // Instance Variables
    int x = 100;
    int y = 300;
    int z = 0;
    // Static Vairable
    static String name = "Raja";
    private void addTwoNumbers(){
        // Local Variables
        int a = 50;
        int b= 100;
        int c = a + b;
        System.out.println(c);
    }

    public static void main(String[] args) {
        TypesOfVariablesExamples variableTypes = new TypesOfVariablesExamples();
        variableTypes.addTwoNumbers();
        int result = variableTypes.x + variableTypes.y;
        System.out.println(result);
        System.out.println(TypesOfVariablesExamples.name);
    }
}
