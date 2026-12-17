package com.family.homeservice.inventory;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
    List<InventoryItem> findAllByOrderByStorageZoneAscNameAsc();
    List<InventoryItem> findByStorageZoneOrderByNameAsc(StorageZone storageZone);
}