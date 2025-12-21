package com.nif.fintrack.dtos;

import jakarta.validation.constraints.NotBlank;

public class LoginResponseDto {
    private String token;
    private String message;

    private String email;


    public LoginResponseDto(){}
    public LoginResponseDto(String email,String token,String message){
        this.email=email;
        this.token=token;
        this.message=message;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
