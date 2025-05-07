package com.example.foodiesapi.service;

import com.example.foodiesapi.io.UserRequest;
import com.example.foodiesapi.io.UserResponse;

public interface UserService {

    //register for new user

    UserResponse registerUser(UserRequest request);
}
