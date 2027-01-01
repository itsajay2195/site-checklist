package com.sitecheck.project;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemStatusHistoryRepository extends JpaRepository<ItemStatusHistory, UUID> {
}
