package com.example.Finovo.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter@Getter
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private Date birthday;
    private String identificationNumber;
    private Address livingAddress;
    private Address invoiceAddress;
    private String phoneNumber;
    private String emailAddress;
}
