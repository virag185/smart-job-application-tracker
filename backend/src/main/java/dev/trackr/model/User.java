package dev.trackr.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="users")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=160) private String email;
    @Column(nullable=false) private String password;
    @Column(nullable=false, length=100) private String name;
    @Column(nullable=false) private Instant createdAt=Instant.now();
    protected User() {}
    public User(String name,String email,String password){this.name=name;this.email=email.toLowerCase();this.password=password;}
    public Long getId(){return id;} public String getEmail(){return email;} public String getPassword(){return password;} public String getName(){return name;}
}
