package com.jwt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.jwt.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
}
