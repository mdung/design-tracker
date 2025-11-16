package com.designtracker.dto.request;

import com.designtracker.model.Feedback.FeedbackStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FeedbackRequest {
    private Long projectId;
    private Long assetId;
    
    @NotBlank
    private String content;
    
    private FeedbackStatus status = FeedbackStatus.NEW;
    private Long parentFeedbackId;
}

