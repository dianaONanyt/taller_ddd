package com.tallerbase.taller.web;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tallerbase.taller.login.domain.Login;
import com.tallerbase.taller.login.domain.LoginDocument;
import com.tallerbase.taller.login.domain.LoginId;
import com.tallerbase.taller.login.domain.LoginPassword;
import com.tallerbase.taller.login.domain.LoginRepository;

@RestController
@RequestMapping("/api/logins")
public class LoginController {
    private final LoginRepository loginRepository;

    public LoginController(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    // Listar todos los logins
    @GetMapping
    public ResponseEntity<List<LoginResponse>> getAllLogins() {
        List<LoginResponse> responses = loginRepository.findAll().stream()
                .map(LoginResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    // Actualizar documento y contraseña de un login existente
    @PutMapping("/{loginId}")
    public ResponseEntity<LoginResponse> updateLogin(
            @PathVariable String loginId,
            @RequestBody UpdateLoginRequest request) {
        return loginRepository.findById(LoginId.of(loginId))
                .map(existing -> {
                    Login updated = Login.restore(
                            existing.getId(),
                            LoginDocument.of(request.getDocument()),
                            LoginPassword.of(request.getPassword()));
                    loginRepository.save(updated);
                    return ResponseEntity.ok(LoginResponse.from(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DTO para update
    public static class UpdateLoginRequest {
        private String document;
        private String password;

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

    // DTO para response
    public static class LoginResponse {
        private String id;
        private String document;
        private String password;

        public static LoginResponse from(Login login) {
            LoginResponse response = new LoginResponse();
            response.id = login.getId().getValue();
            response.document = login.getDocument().getValue();
            response.password = login.getPassword().getValue();
            return response;
        }

        public String getId() {
            return id;
        }

        public String getDocument() {
            return document;
        }

        public String getPassword() {
            return password;
        }
    }
}
