package com.examly.springapp.controller;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.repository.InterviewFeedbackRepository;
import com.examly.springapp.service.InterviewFeedbackService;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

  @Autowired
  InterviewFeedbackService service;

  @PostMapping
  public ResponseEntity<Map<String, Object>> createFeedback(@RequestBody Map<String, Object> feedback) {
    return new ResponseEntity<>(service.createFeedback(feedback), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Map<String, Object>>> getAllFeedbacks() {
    return ResponseEntity.ok(service.getAllFeedbacks());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Map<String, Object>> getFeedbackById(@PathVariable Long id) {
    Map<String, Object> feedback = service.getFeedbackById(id);
    if (feedback == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(feedback);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Map<String, Object>> updateFeedback(@PathVariable Long id, @RequestBody Map<String, Object> updatedFeedback) {
    return ResponseEntity.ok(service.updateFeedback(id, updatedFeedback));
  }

  @GetMapping("/application/{applicationId}")
  public ResponseEntity<List<Map<String, Object>>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
    return ResponseEntity.ok(service.getFeedbacksByJobApplication(applicationId));
  }

}
