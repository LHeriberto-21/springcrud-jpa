package com.heriberto.curso.springboot.app.springbootcrud.repositories;


import com.heriberto.curso.springboot.app.springbootcrud.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
