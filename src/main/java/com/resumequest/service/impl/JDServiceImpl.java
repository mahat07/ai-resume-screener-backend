package com.resumequest.service.impl;

import com.resumequest.entity.JobDescription;
import com.resumequest.repository.JobDescriptionRepository;
import com.resumequest.service.JDService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class JDServiceImpl implements JDService {

    private final JobDescriptionRepository repo;

    @Override
    public JobDescription saveJD(String jdText) {
        JobDescription jd = new JobDescription();
        jd.setJdText(jdText);
        jd.setCreatedAt(LocalDateTime.now());

        return repo.save(jd);
    }
}
