package com.example.lab19.Repository;

import com.example.lab19.Model.UserModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class RealClassUserRepository implements UserRepository {
    private final Map<UUID, UserModel> users = new HashMap<>();
    private int userCount_value = 0;

    @Override
    public UUID addUser(String user) {
        UserModel userModelOnce = new UserModel(UUID.randomUUID(), user, true, false);
        users.put(userModelOnce.getUserID(), userModelOnce);
        return userModelOnce.getUserID();
    }

    @Override
    public UserModel getUserById(UUID userId) {
        return users.get(userId);
    }

    @Override
    public int getUserCount() {
        return userCount_value;
    }

    @Override
    public void decreaseUserCount() {
        --userCount_value;
    }

    @Override
    public void increaseUserCount() {
        userCount_value++;
    }

    @Override
    public List<UserModel> getUserList() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void removeUser(UUID userId) {
        users.remove(userId);
    }

    @Override
    public void setTyping(UUID userID, boolean typing) {
        UserModel userModelOnce = users.get(userID);
        if (userModelOnce != null) {
            userModelOnce.setTyping(typing);
        }
    }

    @Override
    public List<UserModel> getTypingUsers() {
        List<UserModel> usersList = new ArrayList<>();
        for(UserModel userModel : users.values()) {
            if(userModel.isTyping() && userModel.isOnline()) {
                usersList.add(userModel);
            }
        }
        return usersList;
    }
}
