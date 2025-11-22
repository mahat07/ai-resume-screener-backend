package com.resumequest.controller;

import com.resumequest.entity.JobDescription;
import com.resumequest.service.JDService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/jd")
@RequiredArgsConstructor
public class JDController {

    private final JDService service;

    @PostMapping
    public JobDescription saveJD(@RequestBody Map<String, String> req) {
        return service.saveJD(req.get("jd"));
    }
}
