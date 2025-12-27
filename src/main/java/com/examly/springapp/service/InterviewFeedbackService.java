package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class InterviewFeedbackService {
private final Map<Long, Map<String, Object>> feedbacks = new HashMap<>();
  private long nextId = 1;

  public Map<String, Object> createFeedback(Map<String, Object> feedback) {
    long id = nextId++;
    feedback.put("id", id);
    feedbacks.put(id, feedback);
    return feedback;
  }

  public List<Map<String, Object>> getAllFeedbacks() {
    return new ArrayList<>(feedbacks.values());
  }

  public Map<String, Object> getFeedbackById(Long id) {
    Map<String, Object> feedback = feedbacks.get(id);
    return feedback;
  }

  public Map<String, Object> updateFeedback(Long id,Map<String, Object> updatedFeedback) {
    Map<String, Object> existing = feedbacks.get(id);
    existing.putAll(updatedFeedback);
    existing.put("id", id);
    feedbacks.put(id, existing);
    return existing;
  }

public List<Map<String, Object>> getFeedbacksByJobApplication(Long applicationId) {
  List<Map<String, Object>> result = feedbacks.values().stream()
    .filter(f -> {
      Map<String, Object> jobApp = (Map<String, Object>) f.get("jobApplication");
      if (jobApp == null) return false;
      Object id = jobApp.get("applicationId");
      return id != null && Long.valueOf(id.toString()).equals(applicationId);
    })
    .collect(Collectors.toList());
  return result;
}

}
