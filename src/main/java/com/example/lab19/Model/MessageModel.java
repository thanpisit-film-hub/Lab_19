package com.example.lab19.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class MessageModel {
    private UUID messageID;
    private UserModel user;
    private String message;
    private boolean deleted;
}
