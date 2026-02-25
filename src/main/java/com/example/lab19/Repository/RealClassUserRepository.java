package com.example.lab19.Repository;

import com.example.lab19.Model.UserModel;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Repository
public class RealClassUserRepository implements UserRepository {
    private final Map<UUID, UserModel> users = new HashMap<>();

    @Override
    public UUID addUser(String user) {
        UserModel userModelOnce = new UserModel(UUID.randomUUID(), user);
        users.put(userModelOnce.getUserID(), userModelOnce);
        return userModelOnce.getUserID();
    }

    @Override
    public UserModel getUserById(UUID userId) {
        return users.get(userId);
    }
}
