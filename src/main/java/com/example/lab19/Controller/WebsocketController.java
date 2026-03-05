package com.example.lab19.Controller;

import com.example.lab19.DTO.CreateMessage;
import com.example.lab19.DTO.CreteDeleteMessage;
import com.example.lab19.DTO.CreteEditMessage;
import com.example.lab19.DTO.CreteTypingStatus;
import com.example.lab19.Repository.MessageRepository;
import com.example.lab19.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class WebsocketController {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations simpMessageSendingOperations;

    @MessageMapping("/chat/message")
    public void sendMessage(@Payload CreateMessage createMessage, Principal principal) {
        boolean checkState = messageRepository.sendMessage(createMessage.getUserID(), createMessage.getMessage());
        if(checkState) simpMessageSendingOperations.convertAndSend("/topic/messages", messageRepository.getMessages());
        else simpMessageSendingOperations.convertAndSendToUser(principal.getName(),"/queue/errors", "Fail to send message");
    }

    @MessageMapping("/chat/delete-message")
    public void deleteMessageByOwner(@Payload CreteDeleteMessage deleteMessage) {
        boolean checkState = messageRepository.deleteMessage(deleteMessage.getUserID(), deleteMessage.getMessageID());
        if (checkState) {
            simpMessageSendingOperations.convertAndSend("/topic/messages", messageRepository.getMessages());
        }
    }

    @MessageMapping("/chat/edit-message")
    public void editMessageByOwner(@Payload CreteEditMessage editMessage) {
        boolean checkState = messageRepository.editMessageByOwner(editMessage.getUserID(), editMessage.getMessageID(), editMessage.getNewMessage());
        if (checkState) {
            simpMessageSendingOperations.convertAndSend("/topic/messages", messageRepository.getMessages());
        }
    }

    @MessageMapping("/chat/typing")
    public void typing(@Payload CreteTypingStatus typer) {
        userRepository.setTyping(typer.getUserID(), typer.isTyping());
        simpMessageSendingOperations.convertAndSend("/topic/typing", userRepository.getTypingUsers());
    }
}
