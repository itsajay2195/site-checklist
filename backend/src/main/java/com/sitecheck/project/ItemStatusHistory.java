package com.sitecheck.project;

import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "item_status_history")
public class ItemStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemStatus status;

    @Column(length = 2000)
    private String remarks;

    @Column(name = "changed_by", nullable = false)
    private UUID changedBy;

    @Column(name = "changed_at", nullable = false)
    private Instant changedAt;

    protected ItemStatusHistory() {
    }

    public ItemStatusHistory(ProjectItem item) {
        this.itemId = item.getId();
        this.status = item.getStatus();
        this.remarks = item.getRemarks();
        this.changedBy = item.getUpdatedBy();
        this.changedAt = item.getUpdatedAt();
    }
}
