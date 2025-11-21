package com.chiranjivi.CRUDUsingJPA.controller;

import com.chiranjivi.CRUDUsingJPA.dto.RoleDTO;
import com.chiranjivi.CRUDUsingJPA.model.Role;
import com.chiranjivi.CRUDUsingJPA.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // Create a new role
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody RoleDTO dto) {
        Role saved = roleService.createRole(dto);
        return ResponseEntity.ok(saved);
    }

    // List all roles
    @GetMapping
    public ResponseEntity<List<Role>> listRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }
}
