package com.spring.security.demo.Repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.security.demo.Entity.Otp;

public interface Otprepo extends JpaRepository <Otp, Integer> {
	
	
	 Optional<Otp> findByEmailAndOtpCode(String email,String otp);

}
