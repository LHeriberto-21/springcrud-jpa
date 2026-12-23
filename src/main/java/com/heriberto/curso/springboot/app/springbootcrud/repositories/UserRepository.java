package com.heriberto.curso.springboot.app.springbootcrud.repositories;

import com.heriberto.curso.springboot.app.springbootcrud.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
