package com.flipkart.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.user.entity.UserEntity;
import com.flipkart.user.repository.UserRepository;
import com.flipkart.user.request.UserRequest;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity createUser(UserRequest request) {

        UserEntity user = new UserEntity();
      
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        // runtime-only field
        user.setSessionToken("SESSION_" + System.currentTimeMillis());

        UserEntity savedUser = userRepository.save(user);

        System.out.println("SessionToken in JVM: " + savedUser.getSessionToken());

        return savedUser;
    }
}
