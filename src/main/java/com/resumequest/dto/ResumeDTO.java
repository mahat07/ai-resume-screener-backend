package com.resumequest.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResumeDTO {
    private Long id;
    private String filename;
    private String extractedText;
    private LocalDateTime uploadedAt;
}
