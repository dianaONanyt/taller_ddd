package com.tallerbase.taller.login.domain;

import com.tallerbase.taller.shared.domain.AggregateRoot;

public class Login extends AggregateRoot<LoginId> {
    private LoginDocument document;
    private LoginPassword password;

    private Login(LoginId id, LoginDocument document, LoginPassword password) {
        super(id);
        this.document = document;
        this.password = password;
    }

    public static Login create(LoginDocument document, LoginPassword password) {
        return new Login(LoginId.generate(), document, password);
    }

    public static Login restore(LoginId id, LoginDocument document, LoginPassword password) {
        return new Login(id, document, password);
    }

    public static Login createEmpty(LoginId id) {
        return new Login(id, LoginDocument.of("000000"), LoginPassword.of("TempPass1"));
    }

    public LoginPassword getPassword() {
        return password;
    }

    public LoginDocument getDocument() {
        return document;
    }

}