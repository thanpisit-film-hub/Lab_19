package com.example.lab19.configuration;

import com.example.lab19.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class WebsocketEventListener {
    private final UserRepository userRepository;
    private  final SimpMessageSendingOperations messagingTemplate;

    @EventListener
    public void onConnect(SessionConnectedEvent event) {
        userRepository.increaseUserCount();
        messagingTemplate.convertAndSend("/topic/user-number", userRepository.getUserCount());
        messagingTemplate.convertAndSend("/topic/user-list", userRepository.getUserList());
    }

    @EventListener
    public void onDisconnect(SessionDisconnectEvent event) {
        if (event.getUser() != null) {
            try {
                UUID userId = UUID.fromString(event.getUser().getName());
                userRepository.removeUser(userId);
            } catch (IllegalArgumentException ignored) {
                IO.println("User " + event.getUser().getName() + " not found");
            }
        }
        userRepository.decreaseUserCount();
        messagingTemplate.convertAndSend("/topic/user-number", userRepository.getUserCount());
        messagingTemplate.convertAndSend("/topic/user-list", userRepository.getUserList());
    }

    @EventListener
    public void printInfo(SessionConnectedEvent event) {
        IO.println("New user");
        IO.println("Current user: " + userRepository.getUserCount());
    }

    @EventListener
    public void printInfo2(SessionDisconnectEvent event) {
        IO.println("Log out");
        IO.println("Current user: " + userRepository.getUserCount());
    }
}
