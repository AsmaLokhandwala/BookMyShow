package com.example.demo.controller;

import com.example.demo.dtos.SignUpRequestDto;
import com.example.demo.dtos.SignUpResponseDto;
import com.example.demo.models.ResponseStatus;
import com.example.demo.models.User;
import com.example.demo.services.UserService;
import org.springframework.stereotype.Controller;

/*
what user actions will user do on BMS
like : login, sign up, etc...
 */
@Controller
public class UserController {
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    public SignUpResponseDto signUp(SignUpRequestDto signUpRequestDto)
    {
        SignUpResponseDto signUpResponseDto = new SignUpResponseDto();
        try {
            User user = userService.signUp(signUpRequestDto.getName(),
                                            signUpRequestDto.getEmail(),
                        signUpRequestDto.getPassword());
            signUpResponseDto.setUser(user);
            signUpResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
        }
        catch(Exception e)
        {
            signUpResponseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return signUpResponseDto;
    }
}
