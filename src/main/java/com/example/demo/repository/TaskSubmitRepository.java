package com.example.demo.repository;

import com.example.demo.entity.TaskSubmit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskSubmitRepository extends JpaRepository<TaskSubmit, Long> {
    List<TaskSubmit> findByTaskId(Long taskId);
}