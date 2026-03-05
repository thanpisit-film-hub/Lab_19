package com.example.lab19.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CreteDeleteMessage {
    private UUID userID;
    private UUID messageID;
}
