package com.example.demo.dtos;

import lombok.Getter;
import lombok.Setter;
import com.example.demo.models.ResponseStatus;
import com.example.demo.models.User;


@Getter
@Setter
public class SignUpResponseDto {
    //what to return if sign up happens
    //return user object

    private User user;
    private ResponseStatus responseStatus;
}
