package com.yamama.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yamama.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmailAndPassword(String email, String password);
    User findByEmail(String email);
}