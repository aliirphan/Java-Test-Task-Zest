package com.ZEST.JAVA.TEST.repository;

import com.ZEST.JAVA.TEST.entities.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface UserRepository extends JpaRepository<User, Long> {

        Optional<User> findByUsername(String username);
    }

