package com.resumequest.service.impl;

import com.resumequest.dto.MatchReportDTO;
import com.resumequest.entity.MatchReport;
import com.resumequest.repository.MatchReportRepository;
import com.resumequest.service.MatchReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MatchReportServiceImpl implements MatchReportService {

    private final MatchReportRepository repo;

    @Override
    public MatchReportDTO analyze(Long resumeId, Long jdId) {

        MatchReport report = new MatchReport();
        report.setResumeId(resumeId);
        report.setJdId(jdId);
        report.setMatchPercent(75);
        report.setMissingSkills("Docker, AWS, Microservices");
        report.setSuggestedBullets("- Built REST APIs\n- Improved performance by 30%");
        report.setSummary("Good match. Add missing keywords.");
        report.setCreatedAt(LocalDateTime.now());

        repo.save(report);

        MatchReportDTO dto = new MatchReportDTO();
        dto.setId(report.getId());
        dto.setMatchPercent(report.getMatchPercent());
        dto.setMissingSkills(report.getMissingSkills());
        dto.setSuggestedBullets(report.getSuggestedBullets());
        dto.setSummary(report.getSummary());

        return dto;
    }
}
