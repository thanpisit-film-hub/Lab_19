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
    private String userName;

    //พวกนี้สร้างจาก AllArgsConstructor หน่้าตาประมาณนี้
//    public UserModel(UUID userID, String username) {
//        this.userID = userID;
//        this.username = username;
//    }
}
