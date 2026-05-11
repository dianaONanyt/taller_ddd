package com.tallerbase.taller.login.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class LoginPassword extends ValueObject {
    private final String value;

    private LoginPassword(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula o vacía");
        }
        if (value.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres");
        }
        if (!value.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos una letra mayúscula");
        }
        if (!value.matches(".*[0-9].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos un número");
        }
        this.value = value;
    }

    public static LoginPassword of(String value) {
        return new LoginPassword(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof LoginPassword))
            return false;
        LoginPassword that = (LoginPassword) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
