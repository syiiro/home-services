package com.family.homeservice.maintenance;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repository;

    public MaintenanceService(MaintenanceRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<MaintenanceTask> listTasks() {
        return repository.findAllByOrderByNextDueDateAscIdDesc();
    }

    @Transactional
    public MaintenanceTask createTask(MaintenanceCreateRequest req, String actorUsername) {
        MaintenanceTask task = new MaintenanceTask(
                req.getAreaOrItem(),
                req.getLastServicedDate(),
                req.getNextDueDate(),
                req.getNotes(),
                actorUsername
        );
        return repository.save(task);
    }

    @Transactional
    public boolean markServicedToday(Long id, String actorUsername) {
        return repository.findById(id)
                .map(task -> {
                    task.markServicedToday(actorUsername);
                    repository.save(task);
                    return true;
                })
                .orElse(false);
    }

    @Transactional
    public boolean deleteTask(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}