package com.example.demo.review.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long bookingId;  // Ensures only real completed bookings can review

    @Column(nullable = false)
    private Long targetId;   // ID of Guide or Attraction

    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private Integer rating;  // 1 to 5 stars (Mandatory)

    private String comment;  // Optional text feedback

    private LocalDateTime createdAt = LocalDateTime.now();

    public Review() {}

	public Review(Long id, Long bookingId, Long targetId, String userEmail, Integer rating, String comment,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.bookingId = bookingId;
		this.targetId = targetId;
		this.userEmail = userEmail;
		this.rating = rating;
		this.comment = comment;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}

	public Long getTargetId() {
		return targetId;
	}

	public void setTargetId(Long targetId) {
		this.targetId = targetId;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    
}