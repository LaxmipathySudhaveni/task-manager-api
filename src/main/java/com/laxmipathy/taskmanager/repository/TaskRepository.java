package com.laxmipathy.taskmanager.repository;

import com.laxmipathy.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
