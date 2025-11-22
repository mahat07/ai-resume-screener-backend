package com.resumequest.controller;

import com.resumequest.dto.ResumeDTO;
import com.resumequest.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService service;

    @PostMapping("/upload")
    public ResumeDTO upload(@RequestParam("file") MultipartFile file) {
        return service.uploadResume(file);
    }
}
