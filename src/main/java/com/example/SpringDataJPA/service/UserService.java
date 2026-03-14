package com.example.SpringDataJPA.service;

import com.example.SpringDataJPA.model.User;
import com.example.SpringDataJPA.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;

    public Optional<User> findUserById(int id){
        return userRepository.findById(id);
    }
    public void deleteUserById(int id){
         userRepository.deleteById(id);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
