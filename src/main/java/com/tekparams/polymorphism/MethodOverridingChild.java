package com.tekparams.polymorphism;

public class MethodOverridingChild extends MethodOverridingParent {
    protected void multiplyNumbers() {
        int product = a * b * 2; // Modified behavior: multiplying the product by 2
        System.out.println("Modified Product of " + a + " and " + b + " (doubled): " + product);
    }

    public static void main(String[] args) {
        MethodOverridingChild child = new MethodOverridingChild();
        child.multiplyNumbers(); // Calls the overridden method in the child class
        MethodOverridingParent parent = new MethodOverridingParent();
        parent.multiplyNumbers(); // Calls the method in the parent class
    }
}
