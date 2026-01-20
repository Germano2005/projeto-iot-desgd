package com.meuprojeto.springiot.services;

import com.meuprojeto.springiot.models.UserModel;
import com.meuprojeto.springiot.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserModel> listUsers(){
        return userRepository.findAll();
    }

    public UserModel createUser(UserModel userModel){
        return userRepository.save(userModel);

    }
}
