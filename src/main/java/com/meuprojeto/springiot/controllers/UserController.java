package com.meuprojeto.springiot.controllers;

import com.meuprojeto.springiot.models.UserModel;
import com.meuprojeto.springiot.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserModel> list(){
        return userService.listUsers();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserModel create(@RequestBody UserModel userModel){
        return userService.createUser(userModel);
    }
}
