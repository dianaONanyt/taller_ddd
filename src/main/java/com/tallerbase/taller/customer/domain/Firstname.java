package com.tallerbase.taller.customer.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class Firstname extends ValueObject {
    private final String value;

    private Firstname(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if (value.length() > 50) {
            throw new IllegalArgumentException("First name too long");
        }
        this.value = value.trim();
    }

    public static Firstname of(String value) {
        return new Firstname(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Firstname))
            return false;
        Firstname that = (Firstname) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
