package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;
@RestController
@RequestMapping("api/job-applications")

public class JobApplicationController {
    @Autowired
    JobApplicationService service;
    @PostMapping
    public ResponseEntity<?> addJob(@RequestBody JobApplication j){
        if(j==null){
           
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); 
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Created");
    }
    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJob(){
       
            List<JobApplication> ans=service.getAllJobApplication();
            if(!ans.isEmpty()){
            return ResponseEntity.status(HttpStatus.OK).body(ans);
            }
            else{
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> findById(@PathVariable int id){
        JobApplication ans=service.getById(id);
        if(ans==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
        }
        else{
            return ResponseEntity.status(HttpStatus.OK).body(ans.toString());
        }
    }
    @PutMapping("/{id}")
    public JobApplication updateJobApplication(@PathVariable int id){
        return null;
    }
    @DeleteMapping("/{id}")
    public JobApplication deleteJobApplication(@PathVariable int id){
        return null;
    }
    
}
