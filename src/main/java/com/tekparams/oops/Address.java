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
    public String printAddres1(){
        System.out.println(doorNo);
        System.out.println(street);
        System.out.println(city);
        System.out.println(state);
        System.out.println(country);
        System.out.println(pinCode);
        return "address printed";
    }

    public Address(String doorNo, String street, String city, String state, String country, int pinCode) {
        this.doorNo = doorNo;
        this.street = street;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pinCode = pinCode;
    }
    public static void main(String[] args) {
        Address address = new Address();
        Address address1 = new Address("D200","Brigade Road","Bangalore","Karnataka","India",560002);
        address.printAddress();
        System.out.println();
        address1.printAddress();
        String strResult=address1.printAddres1();
        System.out.println(strResult);
    }
}
