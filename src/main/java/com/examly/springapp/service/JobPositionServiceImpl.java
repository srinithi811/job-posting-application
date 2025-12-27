package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    
    @Autowired
    private JobPositionRepository repo;

    @Autowired
    private DepartmentRepository departmentRepo;

    public JobPosition createJobPosition(JobPosition jp) {
        Department dept = departmentRepo
                .findById(jp.getDepartment().getDepartmentId())
                .orElseThrow();
        jp.setDepartment(dept);
        return repo.save(jp);
    }

    public List<JobPosition> getAllJobPositions() {
        return repo.findAll();
    }

    public JobPosition getJobPositionById(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public JobPosition updateJobPosition(Integer id, JobPosition updated) {
        JobPosition existing = repo.findById(id).orElseThrow();

        existing.setPositionTitle(updated.getPositionTitle());
        existing.setDescription(updated.getDescription());
        existing.setLocation(updated.getLocation());
        existing.setExperienceRequired(updated.getExperienceRequired());
        existing.setOpenings(updated.getOpenings());

        return repo.save(existing);
    }
    public List<JobPosition> searchJobPositions(String keyword) {
    return repo.findByPositionTitleContainingIgnoreCase(keyword);
}

}


