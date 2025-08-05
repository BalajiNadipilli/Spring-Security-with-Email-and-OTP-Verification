package com.spring.security.demo.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.security.demo.Entity.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {

	 Optional<Role> findByName(String name);
	
	

}
