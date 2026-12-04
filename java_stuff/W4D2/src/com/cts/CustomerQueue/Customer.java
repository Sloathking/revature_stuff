package com.cts.CustomerQueue;

public class Customer {
    private int id;
    private String name;
    private String address;
    private int requestNumber;

    public Customer(int id, String name, String address, int requestNumber) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.requestNumber = requestNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(int requestNumber) {
        this.requestNumber = requestNumber;
    }
}
