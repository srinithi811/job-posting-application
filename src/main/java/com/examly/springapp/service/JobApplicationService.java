package com.examly.springapp.service;
import java.util.*;
import com.examly.springapp.model.JobApplication;



public interface JobApplicationService {
JobApplication createJobApplication(JobApplication jb);
List<JobApplication> getAllJobApplication();
    JobApplication getById(int id);
}