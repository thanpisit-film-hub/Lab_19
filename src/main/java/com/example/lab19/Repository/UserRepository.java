package com.example.lab19.Repository;

import com.example.lab19.Model.UserModel;

import java.util.UUID;

public interface UserRepository {
    UUID addUser(String user);
    UserModel getUserById(UUID userId);
}
