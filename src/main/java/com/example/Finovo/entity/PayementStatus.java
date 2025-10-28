package com.example.Finovo.entity;

import lombok.Getter;

@Getter
public enum PayementStatus {
    WAITING_FOR_PAYMENT,
    PAID,
    PAYMENT_FAILED,
    CARD_REFUSED,
    PAYEMENT_REFUSED,
    WAITING_FOR_CONFIRMATION
}
