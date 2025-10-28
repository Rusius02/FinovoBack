package com.example.Finovo.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter@Getter
public class Order {
    private List<Product> products;
    private Address shippingAddress;
    private Address fromAddress;
}
