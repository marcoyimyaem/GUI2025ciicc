package com.ciicc.lawnapp;

public class Users {
    private int id;
    private String firstName;
    private String lastName;
    private String mobileNumber;
    private String mpin;

    public Users(int id, String firstName, String lastName, String mobileNumber, String mpin) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobileNumber = mobileNumber;
        this.mpin = mpin;
    }

    // Getters & setters
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMobileNumber() { return mobileNumber; }
    public String getMpin() { return mpin; }

    public void setId(int id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public void setMpin(String mpin) { this.mpin = mpin; }

    @Override
    public String toString() {
        return id + " - " + firstName + " " + lastName;
    }
}
