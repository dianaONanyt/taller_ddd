package com.tallerbase.taller.customer.domain;

import com.tallerbase.taller.shared.domain.AggregateRoot;

public class Customer extends AggregateRoot<CustomerId> {
    private Firstname firstname;
    private Lastname lastname;
    private Phone phone;
    private Address address;
    private Email email;

    private Customer(CustomerId id, Firstname firstname, Lastname lastname, Phone phone, Address address, Email email) {
        super(id);
        this.firstname = firstname;
        this.lastname = lastname;
        this.phone = phone;
        this.address = address;
        this.email = email;
    }

    public static Customer create(Firstname firstname, Lastname lastname, Phone phone, Address address, Email email) {
        return new Customer(CustomerId.generate(), firstname, lastname, phone, address, email);
    }

    public static Customer restore(CustomerId id, Firstname firstname, Lastname lastname, Phone phone, Address address,
            Email email) {
        return new Customer(id, firstname, lastname, phone, address, email);
    }

    public Firstname getFirstname() {
        return firstname;
    }

    public Lastname getLastname() {
        return lastname;
    }

    public Phone getPhone() {
        return phone;
    }

    public Address getAddress() {
        return address;
    }

    public Email getEmail() {
        return email;
    }

    public void updateFirstname(Firstname firstname) {
        this.firstname = firstname;
    }

    public void updateLastname(Lastname lastname) {
        this.lastname = lastname;
    }

    public void updatePhone(Phone phone) {
        this.phone = phone;
    }

    public void updateAddress(Address address) {
        this.address = address;
    }

    public void updateEmail(Email email) {
        this.email = email;
    }
}
