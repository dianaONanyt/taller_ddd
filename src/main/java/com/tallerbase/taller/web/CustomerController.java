package com.tallerbase.taller.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tallerbase.taller.customer.domain.*;
import com.tallerbase.taller.login.domain.Login;
import com.tallerbase.taller.login.domain.LoginDocument;
import com.tallerbase.taller.login.domain.LoginId;
import com.tallerbase.taller.login.domain.LoginPassword;
import com.tallerbase.taller.login.domain.LoginRepository;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerRepository customerRepository;
    private final LoginRepository loginRepository;

    public CustomerController(CustomerRepository customerRepository, LoginRepository loginRepository) {
        this.customerRepository = customerRepository;
        this.loginRepository = loginRepository;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CreateCustomerRequest request) {
        try {
            Customer customer = Customer.create(
                    Firstname.of(request.getFirstName()),
                    Lastname.of(request.getLastName()),
                    Phone.of(request.getPhone()),
                    Address.of(request.getAddress()),
                    Email.of(request.getEmail()));
            Customer saved = customerRepository.save(customer);

            // Crear automáticamente un Login con solo el id y valores temporales válidos
            Login login = Login.restore(
                    LoginId.generate(),
                    LoginDocument.of("000000"), // documento temporal válido
                    LoginPassword.of("TempPass1") // contraseña temporal válida
            );
            loginRepository.save(login);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(CustomerResponse.from(saved));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) {
        return customerRepository.findById(CustomerId.of(customerId))
                .map(customer -> ResponseEntity.ok(CustomerResponse.from(customer)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-email/{email}")
    public ResponseEntity<CustomerResponse> getCustomerByEmail(@PathVariable String email) {
        return customerRepository.findByEmail(Email.of(email))
                .map(customer -> ResponseEntity.ok(CustomerResponse.from(customer)))
                .orElse(ResponseEntity.notFound().build());
    }

    // DTO para request
    public static class CreateCustomerRequest {
        private String firstName;
        private String lastName;
        private String address;
        private String phone;
        private String email;

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

    // DTO para response
    public static class CustomerResponse {
        private String id;
        private String firstName;
        private String lastName;
        private String address;
        private String phone;
        private String email;

        public static CustomerResponse from(Customer customer) {
            CustomerResponse response = new CustomerResponse();
            response.id = customer.getId().getValue();
            response.firstName = customer.getFirstname().getValue();
            response.lastName = customer.getLastname().getValue();
            response.address = customer.getAddress().getValue();
            response.phone = customer.getPhone().getValue();
            response.email = customer.getEmail().getValue();
            return response;
        }

        public String getId() {
            return id;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getAddress() {
            return address;
        }

        public String getPhone() {
            return phone;
        }

        public String getEmail() {
            return email;
        }
    }
}
