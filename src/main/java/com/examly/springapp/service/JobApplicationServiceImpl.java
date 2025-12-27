package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
@Service
public class JobApplicationServiceImpl implements JobApplicationService {
     @Autowired
    JobApplicationRepository repo;

    public JobApplication createJobApplication(JobApplication jb){
        return repo.save(jb);
    }
    public List<JobApplication> getAllJobApplication(){
        return repo.findAll();
    }
    public JobApplication getById(int id){
        return repo.findById(id).orElse(null);
    }
}

