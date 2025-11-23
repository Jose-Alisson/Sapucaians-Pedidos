package br.sapucaians.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PaymentMethod {
    PIX("pix"),
    CARD("card"),
    MONEY("money"),
    OTHER("other");

    private final String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    @JsonCreator
    public static PaymentMethod fromValue(String value) {
        for (PaymentMethod status : values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid payment method: " + value);
    }
}
