package com.sitecheck.template;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
@Entity //maps this class to a table in the database
@Table(name= "checklist_template") //specifies the name of the table in the database

public class ChecklistTemplate{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // so that not accessible outside the class

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Stage stage;

    @Column(name = "company_id")
    private UUID companyId;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false)
    private int position;

    @Column(name = "default_enabled", nullable = false)
    private boolean defaultEnabled;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @OneToMany(mappedBy = "template")
    @OrderBy("position")
    private List<TemplateItem> items = new ArrayList<>();

    protected ChecklistTemplate() {
    }//constructor for JPA

    public Stage getStage() {
        return stage;
    }

    public List<TemplateItem> getItems() {
        return items;
    }

    public boolean isDefaultEnabled() {
    return defaultEnabled;
    }

    public UUID getId() {
    return id;
}

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

}