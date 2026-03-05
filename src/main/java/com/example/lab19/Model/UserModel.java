package com.example.lab19.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class UserModel {
    private UUID userID;
    private String username;
    private boolean online;
    private boolean typing;
}
