package com.designtracker.dto.response;

import com.designtracker.model.Feedback.FeedbackStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackResponse {
    private Long id;
    private Long projectId;
    private String projectName;
    private Long assetId;
    private String assetName;
    private Long userId;
    private String userName;
    private String content;
    private FeedbackStatus status;
    private Long parentFeedbackId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

