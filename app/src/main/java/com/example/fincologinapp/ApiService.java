package com.example.fincologinapp;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("login.php")
    Call<LoginResponse> loginUser(@Body LoginRequest request);

    @POST("register.php")
    Call<GenericResponse> registerUser(@Body RegisterRequest request);
}
