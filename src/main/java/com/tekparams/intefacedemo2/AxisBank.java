package com.tekparams.intefacedemo2;

import com.tekparams.interfacedemo.RBI;

public class AxisBank implements RBI {

    @Override
    public void rateOfInterest() {
        System.out.println(deposit);
        System.out.println("Axis Bank - Rate of Interest is 6.5%");
    }

    @Override
    public void validateKYC() {
        System.out.println(deposit);
        System.out.println("Axis Bank - KYC validation is mandatory");
    }

    public static void main(String[] args) {
        AxisBank axisBank = new AxisBank();
        axisBank.rateOfInterest();
        axisBank.validateKYC();
    }
}
