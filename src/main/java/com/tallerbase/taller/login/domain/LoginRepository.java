package com.tallerbase.taller.login.domain;

import java.util.Optional;
import java.util.List;

public interface LoginRepository {
    Login save(Login login);

    Optional<Login> findById(LoginId id);

    List<Login> findAll();

}
