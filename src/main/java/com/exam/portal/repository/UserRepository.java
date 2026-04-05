package com.exam.portal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.portal.Entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	 Optional<User> findByUsername(String username);
	    boolean existsByUsername(String username);
	    boolean existsByEmail(String email);

}
