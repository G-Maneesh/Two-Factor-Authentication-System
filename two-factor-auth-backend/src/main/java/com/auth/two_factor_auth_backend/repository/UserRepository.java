package com.auth.two_factor_auth_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auth.two_factor_auth_backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

}