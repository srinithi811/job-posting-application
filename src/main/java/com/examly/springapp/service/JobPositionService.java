package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.JobPosition;

public interface JobPositionService {
JobPosition createJobPosition(JobPosition jp);
List<JobPosition> getAllJobPositions();
JobPosition getJobPositionById(Integer id);
JobPosition updateJobPosition(Integer id, JobPosition updated);
List<JobPosition> searchJobPositions(String keyword);
}  