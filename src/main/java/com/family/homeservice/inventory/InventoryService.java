package com.family.homeservice.inventory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> listItems(StorageZone zone) {
        if (zone == null) {
            return repository.findAllByOrderByStorageZoneAscNameAsc();
        }
        return repository.findByStorageZoneOrderByNameAsc(zone);
    }

    @Transactional
    public InventoryItem createItem(InventoryCreateRequest req, String actorUsername) {
        InventoryItem item = new InventoryItem(
                req.getName(),
                req.getStorageZone(),
                req.getQuantity(),
                req.getUnit(),
                req.getLowStockThreshold(),
                req.getExpiryDate(),
                actorUsername
        );
        return repository.save(item);
    }

    @Transactional
    public boolean adjustQuantity(Long id, int delta, String actorUsername) {
        if (delta != 1 && delta != -1) {
            return false;
        }
        return repository.findById(id)
                .map(item -> {
                    item.adjustQuantity(delta, actorUsername);
                    repository.save(item);
                    return true;
                })
                .orElse(false);
    }

    @Transactional
    public boolean deleteItem(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}