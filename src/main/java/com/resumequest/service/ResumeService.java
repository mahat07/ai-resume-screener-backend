package com.resumequest.service;

import com.resumequest.dto.ResumeDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {
    ResumeDTO uploadResume(MultipartFile file);
}
