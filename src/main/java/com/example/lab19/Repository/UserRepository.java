package com.example.lab19.Repository;

import com.example.lab19.Model.UserModel;

import java.util.List;
import java.util.UUID;

public interface UserRepository {
    UUID addUser(String user);
    UserModel getUserById(UUID userId);
    int getUserCount();
    void decreaseUserCount();
    void increaseUserCount();
    List<UserModel> getUserList();
    void removeUser(UUID userId);
    void setTyping(UUID userID, boolean typing);
    List<UserModel> getTypingUsers();
}
