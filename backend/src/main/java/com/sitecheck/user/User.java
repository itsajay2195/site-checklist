//user table
package com.sitecheck.user;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import com.sitecheck.company.Company;

@Entity //maps this class to a table in the database
@Table(name= "users") //specifies the name of the table in the database

public class User{

    @Id //specifies the primary key of the entity
    @GeneratedValue(strategy = GenerationType.UUID)// the id is generated automatically using UUID strategy
    private UUID id; // so that not accessible outside the class

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, length = 200)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 200)
    private Role role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name="deleted_at")
    private Instant deletedAt;

    protected User() {
    }//constructor for JPA

    public User(Company company, String name, String email,String passwordHash, Role role) {
        this.company = company;
        this.name = name;
        this.email = email;
        this.role = role;
        this.passwordHash = passwordHash;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public UUID getId() {
		return id;
	}

	public String getName() {
		return name;
	}

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public UUID getCompanyId() {
        return company.getId();
    }

    public String getPasswordHash() {
    return passwordHash;
    }

}