package com.tallerbase.taller.login.infrastructure;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "logins")
public class LoginEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String document;

    @Column(nullable = false)
    private String password;

    public LoginEntity() {
    }

    public LoginEntity(String id, String document, String password) {
        this.id = id;
        this.document = document;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
