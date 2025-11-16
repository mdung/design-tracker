package com.designtracker.service;

import com.designtracker.dto.request.FeedbackRequest;
import com.designtracker.dto.response.FeedbackResponse;
import com.designtracker.exception.ResourceNotFoundException;
import com.designtracker.model.Feedback;
import com.designtracker.model.Project;
import com.designtracker.model.Asset;
import com.designtracker.model.User;
import com.designtracker.repository.FeedbackRepository;
import com.designtracker.repository.ProjectRepository;
import com.designtracker.repository.AssetRepository;
import com.designtracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final ProjectRepository projectRepository;
    private final AssetRepository assetRepository;
    private final UserRepository userRepository;

    public FeedbackService(FeedbackRepository feedbackRepository, ProjectRepository projectRepository,
                          AssetRepository assetRepository, UserRepository userRepository) {
        this.feedbackRepository = feedbackRepository;
        this.projectRepository = projectRepository;
        this.assetRepository = assetRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public FeedbackResponse createFeedback(FeedbackRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Feedback feedback = new Feedback();
        feedback.setContent(request.getContent());
        feedback.setStatus(request.getStatus());
        feedback.setUser(user);

        if (request.getProjectId() != null) {
            Project project = projectRepository.findById(request.getProjectId())
                    .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
            feedback.setProject(project);
        }

        if (request.getAssetId() != null) {
            Asset asset = assetRepository.findById(request.getAssetId())
                    .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
            feedback.setAsset(asset);
        }

        if (request.getParentFeedbackId() != null) {
            Feedback parentFeedback = feedbackRepository.findById(request.getParentFeedbackId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent feedback not found"));
            feedback.setParentFeedback(parentFeedback);
        }

        feedback = feedbackRepository.save(feedback);
        return mapToResponse(feedback);
    }

    public List<FeedbackResponse> getFeedbackByProject(Long projectId) {
        return feedbackRepository.findByProjectId(projectId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<FeedbackResponse> getFeedbackByAsset(Long assetId) {
        return feedbackRepository.findByAssetId(assetId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public FeedbackResponse getFeedbackById(Long id) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));
        return mapToResponse(feedback);
    }

    @Transactional
    public FeedbackResponse updateFeedback(Long id, FeedbackRequest request) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));

        feedback.setContent(request.getContent());
        feedback.setStatus(request.getStatus());

        feedback = feedbackRepository.save(feedback);
        return mapToResponse(feedback);
    }

    @Transactional
    public FeedbackResponse resolveFeedback(Long id) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));

        feedback.setStatus(com.designtracker.model.Feedback.FeedbackStatus.RESOLVED);
        feedback = feedbackRepository.save(feedback);
        return mapToResponse(feedback);
    }

    @Transactional
    public void deleteFeedback(Long id) {
        if (!feedbackRepository.existsById(id)) {
            throw new ResourceNotFoundException("Feedback not found");
        }
        feedbackRepository.deleteById(id);
    }

    private FeedbackResponse mapToResponse(Feedback feedback) {
        FeedbackResponse response = new FeedbackResponse();
        response.setId(feedback.getId());
        response.setContent(feedback.getContent());
        response.setStatus(feedback.getStatus());
        response.setCreatedAt(feedback.getCreatedAt());
        response.setUpdatedAt(feedback.getUpdatedAt());

        if (feedback.getProject() != null) {
            response.setProjectId(feedback.getProject().getId());
            response.setProjectName(feedback.getProject().getName());
        }

        if (feedback.getAsset() != null) {
            response.setAssetId(feedback.getAsset().getId());
            response.setAssetName(feedback.getAsset().getName());
        }

        if (feedback.getUser() != null) {
            response.setUserId(feedback.getUser().getId());
            response.setUserName(feedback.getUser().getName());
        }

        if (feedback.getParentFeedback() != null) {
            response.setParentFeedbackId(feedback.getParentFeedback().getId());
        }

        return response;
    }
}

