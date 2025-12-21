package com.nif.fintrack.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;
@Entity
@Table(name="users")
public class User {


    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    private String name;
    private String email;

    public User(){}
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }





}
