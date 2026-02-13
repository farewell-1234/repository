package com.example.demo.controller;

import com.example.demo.util.Result;
import com.example.demo.entity.TaskSubmit;
import com.example.demo.service.TaskSubmitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submit")
@RequiredArgsConstructor
public class TaskSubmitController {
    private final TaskSubmitService taskSubmitService;

    @PostMapping("/add")
    public Result<TaskSubmit> add(@RequestBody TaskSubmit submit) {
        return Result.success(taskSubmitService.submit(submit));
    }

    @GetMapping("/list/{taskId}")
    public Result<List<TaskSubmit>> list(@PathVariable Long taskId) {
        return Result.success(taskSubmitService.getByTaskId(taskId));
    }
}