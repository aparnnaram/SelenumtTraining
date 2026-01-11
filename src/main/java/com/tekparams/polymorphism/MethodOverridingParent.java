package com.tekparams.polymorphism;

public class MethodOverridingParent {
    int a=100;
    int b=5;
    int c=0;
    protected void multiplyNumbers(){
        c=a*b;
        System.out.println("The multiplication of two numbers in Parent class: "+c);
    }

    public static void main(String[] args) {
        MethodOverridingParent parent = new MethodOverridingParent();
        parent.multiplyNumbers();

    }
}
