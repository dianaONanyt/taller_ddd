package com.tallerbase.taller.login.domain;

import java.util.Objects;
import java.util.UUID;
import com.tallerbase.taller.shared.domain.ValueObject;

public class LoginId extends ValueObject {

    private final String value;

    private LoginId(String value) {
        this.value = value;
    }

    public static LoginId generate() {
        return new LoginId(UUID.randomUUID().toString());
    }

    public static LoginId of(String value) {
        return new LoginId(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        LoginId loginId = (LoginId) o;
        return Objects.equals(value, loginId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

}
