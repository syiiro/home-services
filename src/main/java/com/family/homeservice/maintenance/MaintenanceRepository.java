package com.family.homeservice.maintenance;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<MaintenanceTask, Long> {
    List<MaintenanceTask> findAllByOrderByNextDueDateAscIdDesc();
}