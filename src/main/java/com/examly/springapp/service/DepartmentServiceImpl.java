package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository repo;

    @Override
    public Department createDepartment(Department p) {
        return repo.save(p);
    }

    @Override
    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    @Override
    public Department getById(int id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    @Override
    public Department updateDepartment(int id, Department obj) {
        Department ans = getById(id);
        ans.setContactEmail(obj.getContactEmail());
        ans.setContactPhone(obj.getContactPhone());
        ans.setDepartmentName(obj.getDepartmentName());
        return repo.save(ans);  // Save the updated department
    }

    @Override
    public Page<Department> getAllDepartmentWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAll(pageable);
    }
}
