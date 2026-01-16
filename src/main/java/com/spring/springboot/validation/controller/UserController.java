package com.spring.springboot.validation.controller;


import com.spring.springboot.validation.dto.UserRequest;
import com.spring.springboot.validation.entity.User;
import com.spring.springboot.validation.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/signup")
    public ResponseEntity<User> saveUser(@RequestBody @Valid UserRequest user) {
        return new ResponseEntity(service.saveUser(user), HttpStatus.CREATED);
    }

    @GetMapping("/fetch")
    public ResponseEntity<List<User>> getAllUser() {
        return ResponseEntity.ok(service.getAllUsers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id){
        return ResponseEntity.ok(service.getUser(id));
    }
 }
