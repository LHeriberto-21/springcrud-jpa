package com.heriberto.curso.springboot.app.springbootcrud.service;

import com.heriberto.curso.springboot.app.springbootcrud.entities.User;

import java.util.List;

public interface UserService {
    List<User> findAll();
    User save(User user);

    boolean existsByUsername(String username);
}
