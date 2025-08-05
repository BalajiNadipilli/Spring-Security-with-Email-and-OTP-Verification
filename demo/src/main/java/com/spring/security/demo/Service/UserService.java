package com.spring.security.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.security.demo.Entity.Role;
import com.spring.security.demo.Entity.User;
import com.spring.security.demo.Repo.RoleRepository;
import com.spring.security.demo.Repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepository;
    
  
    
    
    
    public void registerUser(User user, String roleName) {
        // Check if the role already exists in the database
        Role role = roleRepository.findByName(roleName)
                .orElseGet(() -> {
                    // If the role doesn't exist, create and save it
                    Role newRole = new Role();
                    newRole.setName(roleName);
                    return roleRepository.save(newRole);
                });

        // Assign the role to the user
        user.setRoles(List.of(role));

        // Save the user
        userRepo.save(user);
    }

}
