package com.examly.springapp.service;
import com.examly.springapp.model.User;


import java.util.*;;

public interface UserService {
User addUser(User user) ;
List<User> getAllUsers();
 User getUserById(Long id);
 User updateUser(Long id, User updatedUser);
 
    
} 