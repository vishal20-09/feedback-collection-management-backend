
package com.feedback.collectionmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.feedback.collectionmanagement.dto.FeedbackRequest;
import com.feedback.collectionmanagement.dto.FeedbackUpdateRequest;
import com.feedback.collectionmanagement.model.Feedback;
import com.feedback.collectionmanagement.service.FeedbackService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/feedback")
@PreAuthorize("hasRole('USER')")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Submit feedback
    @PostMapping
    public ResponseEntity<Feedback> submitFeedback(
            @Valid @RequestBody FeedbackRequest request) {

        Feedback feedback = feedbackService.submitFeedback(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(feedback);
    }

    // View feedback submitted by current user
    @GetMapping("/my")
    public ResponseEntity<List<Feedback>> getMyFeedback() {

        return ResponseEntity.ok(feedbackService.getMyFeedback());
    }

    // Update feedback within 15 minutes
    @PutMapping("/{id}")
    public ResponseEntity<Feedback> updateFeedback(
            @PathVariable String id,
            @Valid @RequestBody FeedbackUpdateRequest request) {

        Feedback feedback = feedbackService.updateFeedback(id, request);

        return ResponseEntity.ok(feedback);
    }

    // Delete feedback belonging to current user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(
            @PathVariable String id) {

        feedbackService.deleteFeedback(id);

        return ResponseEntity.noContent().build();
    }
}
