package com.spring.security.demo.securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.Validator;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private MessageSource messageSource;

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
//        registry.addViewController("/").setViewName("index");
        registry.addViewController("/login").setViewName("login");
        registry.addViewController("/register").setViewName("register"); // Added register view
        registry.addViewController("/home").setViewName("home"); // Added home view
        registry.addViewController("/admin/home").setViewName("adminhome");
        registry.addViewController("/user/home").setViewName("userhome"); // Added user home view
        registry.addViewController("/403").setViewName("403"); // Added 403 view
    }

    // Uncomment if you need custom validation with message source
    /*
    @Override
    public Validator getValidator() {
        LocalValidatorFactoryBean factory = new LocalValidatorFactoryBean();
        factory.setValidationMessageSource(messageSource);
        return factory;
    }
    */

    // Uncomment if you need Thymeleaf Spring Security dialect
    /*
    @Bean
    public SpringSecurityDialect securityDialect() {
        return new SpringSecurityDialect();
    }
    */
}