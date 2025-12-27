package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    DepartmentService service;
    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department d){
        Department ans=service.createDepartment(d);
        return ResponseEntity.status(HttpStatus.CREATED).body(ans);
    }
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartment(){
        List<Department> ans=service.getAllDepartments();
        return ResponseEntity.status(HttpStatus.OK).body(ans);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable int id){
        Department ans=service.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(ans);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable int id,@RequestBody Department d){
        Department ans=service.updateDepartment(id,d);
        return ResponseEntity.status(HttpStatus.OK).body(ans);
    }
@GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<Department>> getAllDepartmentWithPagination(@PathVariable
int page,@PathVariable int size){
    return new ResponseEntity<>(service.getAllDepartmentWithPagination(page,size),HttpStatus.OK);
}
}
