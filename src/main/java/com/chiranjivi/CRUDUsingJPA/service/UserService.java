package com.chiranjivi.CRUDUsingJPA.service;

import com.chiranjivi.CRUDUsingJPA.dto.RegisterUser;
import com.chiranjivi.CRUDUsingJPA.model.Role;
import com.chiranjivi.CRUDUsingJPA.model.User;
import com.chiranjivi.CRUDUsingJPA.repository.RoleRepository;
import com.chiranjivi.CRUDUsingJPA.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(RegisterUser request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists!");
        }
        Set<Role> roles = new HashSet<>();
        for(String role :request.getRoleName()){
            Role exsitingrole = roleRepository.findByName(role.toUpperCase())
                    .orElseThrow(() -> new RuntimeException("Role not found!"));
            roles.add(exsitingrole);
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);

        return userRepository.save(user);
    }
}
