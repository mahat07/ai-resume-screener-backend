package com.resumequest.service;

import com.resumequest.dto.MatchReportDTO;

public interface MatchReportService {
    MatchReportDTO analyze(Long resumeId, Long jdId);
}
