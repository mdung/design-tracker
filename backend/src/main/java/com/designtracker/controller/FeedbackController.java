package com.designtracker.controller;

import com.designtracker.dto.request.FeedbackRequest;
import com.designtracker.dto.response.FeedbackResponse;
import com.designtracker.security.SecurityUser;
import com.designtracker.service.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<FeedbackResponse>> getFeedbackByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByProject(projectId));
    }

    @GetMapping("/asset/{assetId}")
    public ResponseEntity<List<FeedbackResponse>> getFeedbackByAsset(@PathVariable Long assetId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByAsset(assetId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeedbackResponse> getFeedbackById(@PathVariable Long id) {
        return ResponseEntity.ok(feedbackService.getFeedbackById(id));
    }

    @PostMapping
    public ResponseEntity<FeedbackResponse> createFeedback(
            @Valid @RequestBody FeedbackRequest request,
            @AuthenticationPrincipal SecurityUser user) {
        return new ResponseEntity<>(
                feedbackService.createFeedback(request, user.getId()),
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FeedbackResponse> updateFeedback(
            @PathVariable Long id,
            @Valid @RequestBody FeedbackRequest request) {
        return ResponseEntity.ok(feedbackService.updateFeedback(id, request));
    }

    @PutMapping("/{id}/resolve")
    public ResponseEntity<FeedbackResponse> resolveFeedback(@PathVariable Long id) {
        return ResponseEntity.ok(feedbackService.resolveFeedback(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }
}

