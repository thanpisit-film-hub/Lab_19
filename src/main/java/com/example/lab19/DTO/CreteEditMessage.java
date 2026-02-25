package com.example.lab19.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CreteEditMessage {
    private UUID userID;
    private UUID messageID;
    private String newMessage;
}
