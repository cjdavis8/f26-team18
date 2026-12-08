package com.example.petpal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.petpal.model.Review;
import com.example.petpal.model.ReviewReply;
import com.example.petpal.service.ReviewService;

import com.example.petpal.model.Provider;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/providers/{id}/reviews")
    public ResponseEntity<List<Review>> getProviderReviews(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByProvider(id));
    }

    @PostMapping("/reviews/{reviewId}/replies")
public ResponseEntity<ReviewReply> replyToReview(
        @PathVariable Long reviewId,
        @RequestBody ReviewReply reply,
        HttpSession session) {

    Provider loggedInProvider = (Provider) session.getAttribute("loggedInProvider");
    if (loggedInProvider == null) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Provider login required");
    }

    Review targetReview = reviewService.getReviewById(reviewId); // or fetch via service/repo
    Long reviewProviderId = targetReview.getProvider() != null ? targetReview.getProvider().getId() : null;
    if (reviewProviderId == null || !reviewProviderId.equals(loggedInProvider.getId())) {
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only reply to reviews on your own profile");
    }

    ReviewReply savedReply = reviewService.replyToReview(reviewId, reply);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedReply);
}
}
