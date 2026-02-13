package com.example.demo.service;

import com.example.demo.entity.TaskSubmit;
import com.example.demo.repository.TaskSubmitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskSubmitService {
    private final TaskSubmitRepository taskSubmitRepository;

    public TaskSubmit submit(TaskSubmit submit) {
        return taskSubmitRepository.save(submit);
    }

    public List<TaskSubmit> getByTaskId(Long taskId) {
        return taskSubmitRepository.findByTaskId(taskId);
    }
}
