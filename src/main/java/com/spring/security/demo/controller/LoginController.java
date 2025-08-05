package com.spring.security.demo.controller;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.security.demo.Entity.Message;
import com.spring.security.demo.Entity.Otp;
import com.spring.security.demo.Entity.User;
import com.spring.security.demo.Repo.MessageRepository;
import com.spring.security.demo.Repo.Otprepo;
import com.spring.security.demo.Service.EmailService;
import com.spring.security.demo.Service.UserService;
import com.spring.security.demo.util.OtpUtil;

@Controller
public class LoginController {
    @Autowired
    private MessageRepository messageRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
     
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private Otprepo otprepo;
    
    
    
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
    	System.out.println("loginnnn");
    	model.addAttribute("secretKey",secretKey);
        return "login"; // Return the name of the login view (e.g., login.html or login.jsp)
    }


//   @PostMapping("/login")
//    public String loginUser(@RequestParam String email, @RequestParam String password, Model model) {
//       System.out.println("Email: " + email);
//       System.out.println("Password: " + password);
//
//        if (userService.loginUser(email, password)) {
//            model.addAttribute("message", "Login Successful!");
//            return "success"; // Redirect to success page or dashboard
//        } else {
//            model.addAttribute("message", "Login Failed. Please check your email and password.");
//            return "login"; // Show login page with failure message
//        }
//    return "redirect:/home";
//    }

    
    
    @PostMapping("/login")
     public String loginUser(@RequestParam String email, @RequestParam String password, Model model, RedirectAttributes redirectAttributes) {
        User user = userService.findByEmail(email);
        
//        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
//            String otp = OtpUtil.generateOtp(6);
//            user.setOtpCode(otp);
//            user.setOtpGeneratedTime(LocalDateTime.now());
//            
//            
//            userService.registerUser(user, password);
//
//            emailService.sendOtpEmail(email, otp);
//            redirectAttributes.addFlashAttribute("email", email);
//            return "redirect:/verify-otp";
//        } else {
//            model.addAttribute("message", "Invalid email or password.");
//            return "login";
//        }
        
        
        
        
        return "redirect:/home";
    }

    
    
    
//    @GetMapping("/generaterOtp")
//    @ResponseBody
//    public String generaterOtp(@RequestParam String email) {
//    	
//        System.out.println("in generate otp");
//        
//        String otp = OtpUtil.generateOtp(6);
//        emailService.sendOtpEmail(email, otp);
//        System.out.println("otppp send " + otp);
//        return "success";
//    }

     
    
    
    @GetMapping("/generaterOtp")
    @ResponseBody
    public String generaterOtp(@RequestParam String email) {
        System.out.println("in generate otp");

        String otp = OtpUtil.generateOtp(6);

        
            emailService.sendOtpEmail(email, otp);
            Otp otpObj=new Otp();
            otpObj.setEmail(email);
            otpObj.setOtpCode(otp);
            otpObj.setOtpGeneratedTime(LocalDateTime.now());
            
            
            otprepo.save(otpObj);
            
            System.out.println("OTP saved: " + otpObj.toString());
            return "success";

    }

    @GetMapping("/verifyOtp")
    @ResponseBody
    public Integer verifyOtp(@RequestParam String email, @RequestParam String otp,Model model) {
    	
    	
        Optional<Otp> verify =otprepo.findByEmailAndOtpCode(email, otp);
        
        System.out.println("otp----------"+otp);
        System.out.println("verify----------"+verify);
        
        if(verify.isEmpty()) {return 400;}


      if ( verify.get().getOtpCode().equals(otp))
    		  {

            Duration duration = Duration.between(verify.get().getOtpGeneratedTime(), LocalDateTime.now());

            if (duration.toMinutes() <= 5) 
            {
            	System.out.println("otp needddd--------"+otp);
           model.addAttribute("message", "Otp sent to mail ");
           

                return 200;
            } else
            
            {
            	
            	  model.addAttribute("error", "Timeout  expired OTP.");
                return 500;
            }
        }else {
        	 model.addAttribute("error", "Invalid OTP.");
        	
        	return 400;
        }

      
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
    	
    	
        return "redirect:/login"; // Return the name of the HTML file for the signup page (signup.html)
    }
    
  
}
