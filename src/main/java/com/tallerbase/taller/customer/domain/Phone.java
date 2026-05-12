package com.tallerbase.taller.customer.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class Phone extends ValueObject {
    private final String value;

    private Phone(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }
        if (!value.matches("\\+?[0-9]{7,15}")) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
        this.value = value;
    }

    public static Phone of(String value) {
        return new Phone(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Phone))
            return false;
        Phone that = (Phone) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
