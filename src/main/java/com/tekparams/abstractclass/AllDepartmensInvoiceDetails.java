package com.tekparams.abstractclass;

public class AllDepartmensInvoiceDetails extends SalesInvoice {
    protected void acerLaptopDetails(){
        System.out.println("Acer Laptop Details: ");
        System.out.println("Model: Acer Aspire 5");
        System.out.println("Processor: Intel Core i5");
        System.out.println("RAM: 8GB");
        System.out.println("Storage: 512GB SSD");
    }
    protected void sonyLaptopDetails(){
        System.out.println("Sony Laptop Details: ");
        System.out.println("Model: Sony Vaio S15");
        System.out.println("Processor: Intel Core i7");
        System.out.println("RAM: 16GB");
        System.out.println("Storage: 1TB SSD");
    }

    public static void main(String[] args) {
        AllDepartmensInvoiceDetails dept = new AllDepartmensInvoiceDetails();
        dept.acerLaptopDetails();
        dept.sonyLaptopDetails();
        dept.lenovaLaptopDetails();
    }
}
