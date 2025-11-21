package com.chiranjivi.CRUDUsingJPA.service;

import com.chiranjivi.CRUDUsingJPA.dto.RoleDTO;
import com.chiranjivi.CRUDUsingJPA.model.Role;
import com.chiranjivi.CRUDUsingJPA.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public Role createRole(RoleDTO dto) {
        String upper = dto.getName().trim().toUpperCase();

        // prevent duplicates
        if (roleRepository.findByName(upper).isPresent()) {
            throw new RuntimeException("Role already exists: " + upper);
        }

        Role role = new Role();
        role.setName(upper);
        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}

