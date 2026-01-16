package com.spring.springboot.validation.service;

import com.spring.springboot.validation.dto.UserRequest;
import com.spring.springboot.validation.entity.User;
import com.spring.springboot.validation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    public User saveUser(UserRequest userRequest){
        User user = new User();
        user.setUserId(0);
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setAge(userRequest.getAge());
        user.setGender(userRequest.getGender());
        user.setMobile(userRequest.getMobile());
        return userRepository.save(user);
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public User getUser(int id) {
        return userRepository.findByUserId(id);
    }
}
