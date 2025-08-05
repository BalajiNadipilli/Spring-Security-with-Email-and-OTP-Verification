package com.spring.security.demo.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="otpdetails")
public class Otp {
// TODO Auto-generated constructor stub
		
		 @Id@GeneratedValue(strategy=GenerationType.AUTO)
		    private Integer id;
		 
		    @Column(nullable=false)
		    private String email;

		    public Integer getId() {
				return id;
			}

			public void setId(Integer id) {
				this.id = id;
			}

			public String getEmail() {
				return email;
			}

			public void setEmail(String email) {
				this.email = email;
			}

			public String getOtpCode() {
				return otpCode;
			}

			public void setOtpCode(String otpCode) {
				this.otpCode = otpCode;
			}

			public LocalDateTime getOtpGeneratedTime() {
				return otpGeneratedTime;
			}

			public void setOtpGeneratedTime(LocalDateTime otpGeneratedTime) {
				this.otpGeneratedTime = otpGeneratedTime;
			}

			@Column(name = "otp_code")
		    private String otpCode;
		    
		    @Column(name = "otp_generated_time")
		    private LocalDateTime otpGeneratedTime;
	
	
	

}
