package com.rikkeiedu.b18_s3.repository;

import com.rikkeiedu.b18_s3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}