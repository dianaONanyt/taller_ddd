package com.tallerbase.taller.login.domain;

import java.util.Objects;
import com.tallerbase.taller.shared.domain.ValueObject;

public class LoginDocument extends ValueObject {
    private final String value;

    private LoginDocument(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("El documento no puede ser nulo o vacío");
        }
        if (!value.matches("[0-9]{6,15}")) {
            throw new IllegalArgumentException(
                    "Formato de documento inválido. Debe contener solo dígitos y tener entre 6 y 15 caracteres.");
        }
        this.value = value;
    }

    public static LoginDocument of(String value) {
        return new LoginDocument(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof LoginDocument))
            return false;
        LoginDocument that = (LoginDocument) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
