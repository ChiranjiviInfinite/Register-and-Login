package com.chiranjivi.CRUDUsingJPA.repository;

import com.chiranjivi.CRUDUsingJPA.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    public Optional<Role> findByName(String name);
}
