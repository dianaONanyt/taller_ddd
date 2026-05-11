package com.tallerbase.taller.login.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginJpaRepository extends JpaRepository<LoginEntity, String> {

}
