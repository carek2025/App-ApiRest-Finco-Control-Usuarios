package com.example.fincologinapp;

public class LoginResponse {
    private boolean success;
    private String token;
    private String message;
    private String nombre; // nuevo
    private String email;  // nuevo

    public boolean isSuccess() { return success; }
    public String getToken() { return token; }
    public String getMessage() { return message; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
}
