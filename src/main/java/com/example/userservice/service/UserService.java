package com.example.userservice.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exception.UserNotFoundException;
import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public User register(User user){
        return userRepository.save(user);
    }

    public Optional<User> login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);
        if(user.isPresent() && user.get().getPassword().equals(password)){
            return user;
        }
    
        return Optional.empty();
        
    }
    public Optional<User> getUserProfile(Long id){
        return userRepository.findById(id);
    }
}
