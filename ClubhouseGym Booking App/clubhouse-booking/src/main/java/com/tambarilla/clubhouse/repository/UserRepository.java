package com.tambarilla.clubhouse.repository;

import com.tambarilla.clubhouse.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByVillaNo(String villaNo);
    boolean existsByEmail(String email);
}
