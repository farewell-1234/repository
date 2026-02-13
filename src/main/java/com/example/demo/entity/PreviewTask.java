package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "preview_task")
@Data
public class PreviewTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private String knowledgePoint;
    private Long teacherId;
    private Long classId;
    private LocalDateTime deadline;
    private LocalDateTime createTime;
}