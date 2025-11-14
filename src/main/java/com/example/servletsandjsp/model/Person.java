package com.example.servletsandjsp.model;

import java.io.Serializable;

// JavaBean
public class Person implements Serializable {
    private String firstName;
    private String lastName;

    public Person() {
        this.firstName = "UnKnown";
        this.lastName = "UnKnown";
    }

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
