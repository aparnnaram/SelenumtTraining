package com.tekparams.oops;

public class Address {
    private String doorNo;
    private String street;
    private String city;
    private String state;
    private String country;
    private int pinCode;

    // Default Constructor
    private Address() {
        doorNo = "D100";
        street = "MG Road";
        city = "Bangalore";
        state = "Karnataka";
        country = "India";
        pinCode = 560001;
    }

    private void printAddress() {
//        System.out.println(doorNo + ", " + street + ", " + city + ", " + state + ", " + country + " - " + pinCode);
        System.out.println(doorNo);
        System.out.println(street);
        System.out.println(city);
        System.out.println(state);
        System.out.println(country);
        System.out.println(pinCode);
    }

    //    public Address(String doorNo, String street, String city, String state, String country, String pinCode) {
//        this.doorNo = doorNo;
//        this.street = street;
//        this.city = city;
//        this.state = state;
//        this.country = country;
//        this.pinCode = pinCode;
//    }
    public static void main(String[] args) {
        Address address = new Address();
        address.printAddress();
    }
}
