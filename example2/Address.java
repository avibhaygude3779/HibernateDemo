package com.example2;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int address_id;
    @Column(length = 50,name = "STREET")
    private String street;
    @Column(length = 50,name = "CITY")
    private String city;
    private boolean isOpen;

    //transient means this variable is not consider as column
    @Transient
    private double x;


    @Column(name = "added_date")
    private LocalDate addedDate;
   // @Lob
    //private byte[] image;

    public Address() {
    }

    public Address(int address_id, String street, String city, boolean isOpen, double x, LocalDate addedDate) {
        this.address_id = address_id;
        this.street = street;
        this.city = city;
        this.isOpen = isOpen;
        this.x = x;
        this.addedDate = addedDate;
       // this.image = image;
    }

    public int getAddress_id() {
        return address_id;
    }

    public void setAddress_id(int address_id) {
        this.address_id = address_id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public LocalDate getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(LocalDate addedDate) {
        this.addedDate = addedDate;
    }


}
