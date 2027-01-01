package com.sitecheck.template;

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

@Entity //maps this class to a table in the database
@Table(name= "template_item") //specifies the name of the table in the database

public class TemplateItem{
    @Id //specifies the primary key of the entity
    @GeneratedValue(strategy = GenerationType.UUID)// the id is generated automatically using UUID strategy
    private UUID id; // so that not accessible outside the class

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "template_id")
    private ChecklistTemplate template;

    @Column(name = "parent_id")
    private UUID parentId;

    @Column(nullable = false, length = 500)
    private String title;
    
    @Column(nullable = false)
    private int position;

    @Column(name="deleted_at")
    private Instant deletedAt;

    protected TemplateItem() {
    }//constructor for JPA


    public UUID getId() {
        return id;
    }


    public UUID getParentId() {
        return parentId;
    }

    public String getTitle() {
        return title;
    }

    public int getPosition() {
        return position;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

}