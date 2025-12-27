package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.controller.DepartmentController;
import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentService{
 @Autowired
 DepartmentRepository repo;

 public Department createDepartment(Department p){
    return repo.save(p);
 }
 public List<Department> getAllDepartments(){
    return repo.findAll();
 }
 public Department getById(int id) {
   return repo.findById(id).get();
 }
 public Department updateDepartment(int id,Department obj){
   Department ans=getById(id);
   ans.setContactEmail(obj.getContactEmail());
   ans.setContactPhone(obj.getContactPhone());
   ans.setDepartmentName(obj.getDepartmentName());
   return ans;
 }
public Page<Department> getAllDepartmentWithPagination(int page,int size){
  Pageable pageable = PageRequest.of(page,size);
return repo.findAll(pageable);


}

}



