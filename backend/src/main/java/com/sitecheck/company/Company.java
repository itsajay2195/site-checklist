//a row in the table

package com.sitecheck.company;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //maps this class to a table in the database
@Table(name = "company") //specifies the name of the table in the database
public class Company {

	@Id //specifies the primary key of the entity
	@GeneratedValue(strategy = GenerationType.UUID)// the id is generated automatically using UUID strategy
	private UUID id;

	@Column(nullable = false, length = 200)
	private String name;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	@Column(name = "updated_at", nullable = false)
	private Instant updatedAt;

	@Column(name = "deleted_at")
	private Instant deletedAt;

	protected Company() {
	}

	public Company(String name) {
		this.name = name;
		this.createdAt = Instant.now();
		this.updatedAt = this.createdAt;
	}

	public UUID getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public boolean isDeleted() {
	return deletedAt != null;
}
}