package com.tekparams.interfacedemo;

public interface RBI {
    double deposit=10000.00;
    void rateOfInterest();
    void validateKYC();
}
class SBI implements RBI{
    public void rateOfInterest(){
        System.out.println("The rate of interest in SBI is 7%");
    }
    public void validateKYC(){
        System.out.println("KYC is validated using Aadhaar Card in SBI");
    }

}
class ICICI implements RBI{
    public void rateOfInterest(){
        System.out.println("The rate of interest in ICICI is 8%");
    }
    public void validateKYC(){
        System.out.println("KYC is validated using PAN Card in ICICI");
    }
}

