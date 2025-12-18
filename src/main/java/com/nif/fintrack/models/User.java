package com.nif.fintrack.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;
@Entity
@Table(name="User")
public class User {


    @Id
    private String id;
    private String name;
    private String email;

    public User(){}
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public User(String id, String name, String email) {
        this.id = id;
        this.name=name;
        this.email = email;
    }

    public String getId() {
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
