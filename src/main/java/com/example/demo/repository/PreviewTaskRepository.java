package com.example.demo.repository;

import com.example.demo.entity.PreviewTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreviewTaskRepository extends JpaRepository<PreviewTask, Long> {
    List<PreviewTask> findByClassId(Long classId);
}