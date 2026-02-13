package com.example.demo.service;

import com.example.demo.entity.PreviewTask;
import com.example.demo.repository.PreviewTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PreviewTaskService {
    private final PreviewTaskRepository previewTaskRepository;

    public PreviewTask save(PreviewTask task) {
        return previewTaskRepository.save(task);
    }

    public List<PreviewTask> getByClassId(Long classId) {
        return previewTaskRepository.findByClassId(classId);
    }
}