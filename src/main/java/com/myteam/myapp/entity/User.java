package com.myteam.myapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Getter @Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    protected User() {}

//    public Long getId() { return userId; }
//    public String getEmail() { return email; }
//    public String getPassword() { return passwordHash; }
//
//    public void setPassword(String passwordHash) {
//        this.passwordHash = passwordHash;
//    }
}
