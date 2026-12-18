
package com.feedback.collectionmanagement.service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.feedback.collectionmanagement.dto.FeedbackRequest;
import com.feedback.collectionmanagement.dto.FeedbackUpdateRequest;
import com.feedback.collectionmanagement.model.Feedback;
import com.feedback.collectionmanagement.model.User;
import com.feedback.collectionmanagement.repository.FeedbackRepository;
import com.feedback.collectionmanagement.repository.UserRepository;

@Service
public class FeedbackService {

    private static final Duration EDIT_TIME_LIMIT =
            Duration.ofMinutes(15);

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;

    public FeedbackService(
            FeedbackRepository feedbackRepository,
            UserRepository userRepository) {

        this.feedbackRepository = feedbackRepository;
        this.userRepository = userRepository;
    }

    // Get currently authenticated user
    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"));
    }

    // Submit feedback
    public Feedback submitFeedback(FeedbackRequest request) {

        User user = getCurrentUser();

        Instant now = Instant.now();

        Feedback feedback = Feedback.builder()
                .userId(user.getId())
                .subject(request.getSubject())
                .message(request.getMessage())
                .rating(request.getRating())
                .createdAt(now)
                .updatedAt(now)
                .build();

        return feedbackRepository.save(feedback);
    }

    // View feedback submitted by current user
    public List<Feedback> getMyFeedback() {

        User user = getCurrentUser();

        return feedbackRepository
                .findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    // Update feedback within 15 minutes
    public Feedback updateFeedback(
            String feedbackId,
            FeedbackUpdateRequest request) {

        User user = getCurrentUser();

        Feedback feedback = feedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Feedback not found"));

        if (!feedback.getUserId().equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot edit another user's feedback");
        }

        Instant deadline = feedback.getCreatedAt()
                .plus(EDIT_TIME_LIMIT);

        if (!Instant.now().isBefore(deadline)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Feedback can only be edited within 15 minutes of submission");
        }

        feedback.setSubject(request.getSubject());
        feedback.setMessage(request.getMessage());
        feedback.setRating(request.getRating());
        feedback.setUpdatedAt(Instant.now());

        return feedbackRepository.save(feedback);
    }

    // Delete feedback belonging to current user
    public void deleteFeedback(String feedbackId) {

        User user = getCurrentUser();

        Feedback feedback = feedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Feedback not found"));

        if (!feedback.getUserId().equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot delete another user's feedback");
        }

        feedbackRepository.delete(feedback);
    }

    // Admin: View all feedback
    public List<Feedback> getAllFeedback() {

        return feedbackRepository.findAll();
    }

    // Admin: View individual feedback by ID
    public Feedback getFeedbackById(String feedbackId) {

        return feedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Feedback not found"));
    }
}
