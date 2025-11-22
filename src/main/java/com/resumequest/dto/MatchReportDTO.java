package com.resumequest.dto;

import lombok.Data;

@Data
public class MatchReportDTO {
    private Long id;
    private int matchPercent;
    private String missingSkills;
    private String suggestedBullets;
    private String summary;
}
