//package com.spring.security.demo.securityconfig;
//
//import org.apache.commons.codec.digest.DigestUtils;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Service;
//
//import java.util.Objects;
//
//@Service
//public class CustomPasswordEncoder implements PasswordEncoder {
//      // Add this
//    
//    @Override
//    public String encode(CharSequence rawPassword) {
//        return  DigestUtils.sha256Hex(DigestUtils.sha256Hex(rawPassword.toString()));
//    }
//
//    @Override
//    public boolean matches(CharSequence rawPassword, String encodedPassword) {
//        if (encodedPassword == null) return false;
//        
//        // Remove prefix if present
//       
//        
//        String rawEncoded = DigestUtils.sha256Hex(DigestUtils.sha256Hex(rawPassword.toString()));
//        return Objects.equals(rawEncoded, encodedPassword);
//    }
//}