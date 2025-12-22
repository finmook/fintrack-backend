package com.nif.fintrack.controllers;

import com.nif.fintrack.dtos.LoginRequestDto;
import com.nif.fintrack.dtos.LoginResponseDto;
import com.nif.fintrack.dtos.RegisterRequestDto;
import com.nif.fintrack.models.User;
import com.nif.fintrack.repositories.UserRepository;
import com.nif.fintrack.utils.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequestDto registerRequestDto){
        try{
            User user=new User(registerRequestDto.getName(),registerRequestDto.getEmail(),passwordEncoder.encode(registerRequestDto.getPassword()));
            userRepository.save(user);
        }catch(DataIntegrityViolationException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
        return "Register successful";

    }

    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto loginRequestDto){
        User user=userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or Invalid password"));
        if(!passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or Invalid password");
        }
        String token= jwtUtil.generateToken(user.getEmail());
        return new LoginResponseDto(user.getId(),user.getEmail(),token,"Login successful");
    }
}