package com.designtracker.repository;

import com.designtracker.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByProjectId(Long projectId);
    List<Feedback> findByAssetId(Long assetId);
    List<Feedback> findByParentFeedbackId(Long parentFeedbackId);
}

