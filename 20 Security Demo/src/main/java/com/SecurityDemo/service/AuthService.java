package com.SecurityDemo.service;

import com.SecurityDemo.dto.UserRegisterRequestDto;
import com.SecurityDemo.dto.UserRegisterResponseDto;
import com.SecurityDemo.entity.User;
import com.SecurityDemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor //This annotation will help to do the constructor injection using lombok
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //Function to register the user in the database...
    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto){
        //Converting the userRegisterRequestDto to user to save it in the Database
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);

        //Saving the user to the database
        User savedUser = userRepository.save(user);

        //Converting the saved user to UserRegisterResponseDto to send only specific information
        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(savedUser.getUsername());
        userRegisterResponseDto.setMessage("User Saved Successfully...");

        return userRegisterResponseDto;
    }
}
