package com.example.Finovo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter@Getter
public class Company {
    private String name;
    private String VATNumber;
    private Address invoiceAddress;

}
