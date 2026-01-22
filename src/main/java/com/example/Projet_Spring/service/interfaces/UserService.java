package com.example.Projet_Spring.service.interfaces;


import com.example.Projet_Spring.model.User;
import com.example.Projet_Spring.model.Role;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User updateUser(User user);
    void deleteUser(Long userId);
    User getUserById(Long id);
    List<User> getAllUsers();
    List<User> getUsersByRole(Role role);
}

