package com.tallerbase.taller.login.infrastructure;

import org.springframework.stereotype.Repository;
import com.tallerbase.taller.login.domain.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class LoginRepositoryImpl implements LoginRepository {
    private final LoginJpaRepository jpaRepository;

    public LoginRepositoryImpl(LoginJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Login save(Login login) {
        LoginEntity entity = new LoginEntity(
                login.getId().getValue(),
                login.getDocument().getValue(),
                login.getPassword().getValue());
        jpaRepository.save(entity);
        return login;
    }

    @Override
    public Optional<Login> findById(LoginId id) {
        return jpaRepository.findById(id.getValue())
                .map(this::toDomain);
    }

    @Override
    public List<Login> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private Login toDomain(LoginEntity entity) {
        return Login.restore(
                LoginId.of(entity.getId()),
                LoginDocument.of(entity.getDocument()),
                LoginPassword.of(entity.getPassword()));
    }
}
