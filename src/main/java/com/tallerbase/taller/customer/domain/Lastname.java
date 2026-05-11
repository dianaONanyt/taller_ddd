package com.tallerbase.taller.customer.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class Lastname extends ValueObject {
    private final String value;

    private Lastname(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if (value.length() > 50) {
            throw new IllegalArgumentException("Last name too long");
        }
        this.value = value.trim();
    }

    public static Lastname of(String value) {
        return new Lastname(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Lastname))
            return false;
        Lastname that = (Lastname) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
