package com.tallerbase.taller.customer.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class Address extends ValueObject {
    private final String value;

    private Address(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        if (value.length() > 200) {
            throw new IllegalArgumentException("Address too long");
        }
        this.value = value.trim();
    }

    public static Address of(String value) {
        return new Address(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Address))
            return false;
        Address that = (Address) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
