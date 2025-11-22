package com.resumequest.service.impl;

import com.resumequest.dto.ResumeDTO;
import com.resumequest.entity.Resume;
import com.resumequest.repository.ResumeRepository;
import com.resumequest.service.ResumeService;
import com.resumequest.utils.ResumeExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository repo;

    @Override
    public ResumeDTO uploadResume(MultipartFile file) {

        String text = ResumeExtractor.extractText(file);

        Resume resume = new Resume();
        resume.setFilename(file.getOriginalFilename());
        resume.setExtractedText(text);
        resume.setUploadedAt(LocalDateTime.now());

        repo.save(resume);

        ResumeDTO dto = new ResumeDTO();
        dto.setId(resume.getId());
        dto.setFilename(resume.getFilename());
        dto.setExtractedText(resume.getExtractedText());
        dto.setUploadedAt(resume.getUploadedAt());

        return dto;
    }
}
