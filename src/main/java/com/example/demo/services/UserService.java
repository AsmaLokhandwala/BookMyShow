package com.example.demo.services;

import com.example.demo.configs.BCryptPasswordEncoderConfig;
import com.example.demo.exception.UserAlreadyExistsException;
import com.example.demo.models.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public User signUp(String name,
                       String email,
                       String password)
    {

        //1.validate the user
        Optional<User> optionalUser = userRepository.findByEmail(email);

        User user = null;

        if(optionalUser.isPresent())
        {
            //throw exception that user already exists
            throw new UserAlreadyExistsException("User already exists");
        }
        else
        {
            //1.save user in db
            user = new User();
            user.setName(name);
            user.setEmail(email);

            //2. save encrypted password of the user
            user.setPassword(bCryptPasswordEncoder.encode(password));

            userRepository.save(user);
        }

        return user;
    }
}
