package com.example.Projet_Spring.repository;

import com.example.Projet_Spring.model.User;
import com.example.Projet_Spring.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    Optional<User> findByUsername(String username);
    List<User> findByEmail(String email);


    List<User> findByRole(Role role);


    List<User> findByUsernameContainingIgnoreCase(String keyword);
}

