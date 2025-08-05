package com.spring.security.demo.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.security.demo.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>
	{
	    Optional<User> findByEmail(String email);
	}
