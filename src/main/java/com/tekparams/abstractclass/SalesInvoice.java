package com.tekparams.abstractclass;

public abstract class SalesInvoice {
    abstract protected void acerLaptopDetails();
    abstract protected void sonyLaptopDetails();
//    abstract protected void hpLaptopDetails();
    protected void lenovaLaptopDetails(){
        System.out.println("Lenova Laptop Details: ");
        System.out.println("Model: Lenova ThinkPad X1 Carbon");
        System.out.println("Processor: Intel Core i7");
        System.out.println("RAM: 16GB");
        System.out.println("Storage: 512GB SSD");
        System.out.println("Price: $1400");
    }
}
