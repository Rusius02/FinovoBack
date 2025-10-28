package com.example.Finovo.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter@Getter
public class Invoice {
    private List<Product> products;
    private double totalAmount;
}
