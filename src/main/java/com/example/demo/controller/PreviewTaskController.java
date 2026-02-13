package com.example.demo.controller;

import com.example.demo.util.Result;
import com.example.demo.entity.PreviewTask;
import com.example.demo.service.PreviewTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
@RequiredArgsConstructor
public class PreviewTaskController {
    private final PreviewTaskService previewTaskService;

    @PostMapping("/add")
    public Result<PreviewTask> add(@RequestBody PreviewTask task) {
        return Result.success(previewTaskService.save(task));
    }

    @GetMapping("/list/{classId}")
    public Result<List<PreviewTask>> list(@PathVariable Long classId) {
        return Result.success(previewTaskService.getByClassId(classId));
    }
}