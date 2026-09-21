package com.klu.userservice.service;

import com.klu.userservice.dto.*;

import java.util.List;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    LoginResponse loginUser(LoginRequest request);

    UserResponse createManager(ManagerRequest request);

    List<UserResponse> getAllUsers();

    List<UserResponse> getAllManagers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, RegisterRequest request);

    void deleteUser(Long id);
}
