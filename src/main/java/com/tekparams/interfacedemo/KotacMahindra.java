package com.tekparams.interfacedemo;

public class KotacMahindra implements RBI {

    @Override
    public void rateOfInterest() {
        System.out.println("Rate of Interest is 10%");
    }

    @Override
    public void validateKYC() {
        System.out.println("KYC is Validated");
    }

    public static void main(String[] args) {
        KotacMahindra kotacMahindra = new KotacMahindra();
        kotacMahindra.rateOfInterest();
        kotacMahindra.validateKYC();
    }
}
