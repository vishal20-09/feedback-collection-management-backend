
package com.feedback.collectionmanagement.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.feedback.collectionmanagement.model.Feedback;

@Repository
public interface FeedbackRepository extends MongoRepository<Feedback, String> {

    // Get all feedback submitted by a particular user
    List<Feedback> findByUserIdOrderByCreatedAtDesc(String userId);

}
