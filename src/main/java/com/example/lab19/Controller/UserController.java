package com.example.lab19.Controller;

import com.example.lab19.DTO.CreteUser;
import com.example.lab19.Model.UserModel;
import com.example.lab19.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;
    private  final SimpMessageSendingOperations messagingTemplate;

    @PostMapping("/add")
    public UUID addUser(@RequestBody CreteUser user) {
        UUID uuid = userRepository.addUser(user.getUsername());
        messagingTemplate.convertAndSend("/topic/user-list", userRepository.getUserList());
        return uuid;
    }

    @GetMapping("/user-number")
    public int getUserNumber() {
        return userRepository.getUserCount();
    }

    @GetMapping("/user-list")
    public List<UserModel> getUserList() {
        return userRepository.getUserList();
    }
}