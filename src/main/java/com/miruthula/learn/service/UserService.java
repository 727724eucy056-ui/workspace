package com.miruthula.learn.service;

import java.util.List;

import com.miruthula.learn.model.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User updateUserById(Long id,User user);
    void deleteUserById(Long id);
    
}
