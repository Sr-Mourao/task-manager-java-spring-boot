package com.mourao.task_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mourao.task_manager.model.TaskEntity;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
}