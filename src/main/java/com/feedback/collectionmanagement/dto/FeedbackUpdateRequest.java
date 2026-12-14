
package com.feedback.collectionmanagement.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class FeedbackUpdateRequest {

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotBlank(message = "Feedback message is required")
    private String message;

    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer rating;
}
