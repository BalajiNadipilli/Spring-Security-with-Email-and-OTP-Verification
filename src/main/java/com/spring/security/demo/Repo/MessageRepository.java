package com.spring.security.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.security.demo.Entity.Message;
  @Repository
public interface MessageRepository extends JpaRepository<Message, Integer>{

	}

