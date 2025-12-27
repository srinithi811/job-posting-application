package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.*;
import com.examly.springapp.model.Department;

public interface DepartmentService {
Department createDepartment(Department p);
List<Department> getAllDepartments();
Department getById(int id);
Department updateDepartment(int id,Department obj);
Page<Department> getAllDepartmentWithPagination(int page,int size);

} 



