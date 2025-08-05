package com.spring.security.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.security.demo.Entity.Message;
import com.spring.security.demo.Entity.User;
import com.spring.security.demo.Repo.MessageRepository;
import com.spring.security.demo.Service.UserService;

@Controller
public class LoginController {
    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Value("${siteKey}")
    private String secretKey;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("msgs", messageRepository.findAll());
        return "index";
    }

    @PostMapping("/messages")
    public String saveMessage(Message message) {
        messageRepository.save(message);
        return "redirect:/home";
    }
    
    @GetMapping("/login")
    public String loginPage(Model model) {
    	System.out.println("svsgvhxvashxvhsvchscvhcv");
    	model.addAttribute("secretKey",secretKey);
        return "login"; // Return the name of the login view (e.g., login.html or login.jsp)
    }


   @PostMapping("/login")
    public String loginUser(@RequestParam String email, @RequestParam String password, Model model) {
       System.out.println("Email: " + email);
       System.out.println("Password: " + password);

//////        if (userService.loginUser(email, password)) {
//////            model.addAttribute("message", "Login Successful!");
//////            return "success"; // Redirect to success page or dashboard
//////        } else {
//////            model.addAttribute("message", "Login Failed. Please check your email and password.");
//////            return "login"; // Show login page with failure message
//////        }
    return "redirect:/home";
    }


    
    
    @GetMapping("/signup")
    public String showSignupForm() {
        return "signup";
    }
    
    
    @PostMapping("/signup")
    public String showSignupForm(User user, @RequestParam String role,Model model ) {
    	
    	
    	user.setPassword(passwordEncoder.encode(user.getPassword()));
    	
    	System.out.println("rolesssssssss"+role);
  
    	
    	userService.registerUser(user, role);
    
    
    	model.addAttribute("message", "User registered successfully!");
    	
    	
        return "redirect:/signup"; // Return the name of the HTML file for the signup page (signup.html)
    }
    
  
}
