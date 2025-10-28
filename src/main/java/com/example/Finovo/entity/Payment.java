package com.example.Finovo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter@Getter
public class Payment {
    private String fromIBAN;
    private String toIBAN;
    private PayementStatus payementStatus;
}
