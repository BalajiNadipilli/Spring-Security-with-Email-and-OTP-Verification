package com.spring.security.demo.exceptionhandler;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.spring.security.demo.Service.RecaptchaService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
	public class CaptchaVerificationFilter extends OncePerRequestFilter {
//		 private static final Logger logger = LoggerFactory.getLogger(CaptchaVerificationFilter.class);
		 
		@Autowired
		private RecaptchaService recaptchaService;

		protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
				throws ServletException, IOException {
			String recaptchaResponse = request.getParameter("g-recaptcha-response");
			String requestURI = request.getServletContext().getContextPath()
					+ ((HttpServletRequest) request).getServletPath();
			if(requestURI.equalsIgnoreCase("/login")) {
			if (recaptchaResponse != null) {
				if (!isCaptchaValid(recaptchaResponse, request)) {
					response.sendRedirect("./login?captcha_error=true");
					return;

				}
			}
			}
			filterChain.doFilter(request, response);
		}

		
		private boolean isCaptchaValid(String recaptchaResponse, HttpServletRequest request) {
			String ip = request.getRemoteAddr();
			String captchaVerifyMessage = recaptchaService.verifyRecaptcha(ip, recaptchaResponse);
			if (!captchaVerifyMessage.equals("")) {
				return false;
			}
			return true;
		}


		

}
