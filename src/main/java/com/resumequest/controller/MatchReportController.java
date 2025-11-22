package com.resumequest.controller;

import com.resumequest.dto.MatchReportDTO;
import com.resumequest.repository.MatchReportRepository;
import com.resumequest.service.MatchReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/match")
@RequiredArgsConstructor
public class MatchReportController {

    private final MatchReportService service;
    private final MatchReportRepository repo;

    @PostMapping("/{resumeId}/{jdId}")
    public MatchReportDTO analyze(
            @PathVariable Long resumeId,
            @PathVariable Long jdId
    ) {
        return service.analyze(resumeId, jdId);
    }

    @GetMapping("/history")
    public List<MatchReportDTO> getHistory() {
        return repo.findAll()
                .stream()
                .map(r -> {
                    MatchReportDTO dto = new MatchReportDTO();
                    dto.setId(r.getId());
                    dto.setMatchPercent(r.getMatchPercent());
                    dto.setMissingSkills(r.getMissingSkills());
                    dto.setSuggestedBullets(r.getSuggestedBullets());
                    dto.setSummary(r.getSummary());
                    return dto;
                })
                .toList();
    }
}
