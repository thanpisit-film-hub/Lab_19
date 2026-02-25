package com.example.lab19.Controller;

import com.example.lab19.DTO.CreateMessage;
import com.example.lab19.DTO.CreteEditMessage;
import com.example.lab19.Model.MessageModel;
import com.example.lab19.Repository.MessageRepository;
import com.example.lab19.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {
    private final MessageRepository messageRepository;

//    public MessageController(MessageRepository messageRepository) {
//        this.messageRepository = messageRepository;
//    }

    @GetMapping
    public List<MessageModel> getMessages() {
        return messageRepository.getMessages();
    }

    @PostMapping("/send")
    public boolean sendMessage(@RequestBody CreateMessage message) {
        return messageRepository.sendMessage(message.getUserID(), message.getMessage());
    }

    @DeleteMapping("/{userID}/{messageID}")
    public boolean deleteMessage(@PathVariable("userID") UUID userID, @PathVariable("messageID") UUID messageID) {
        return messageRepository.deleteMessage(userID, messageID);
    }

    @GetMapping("/search")
    public List<MessageModel> getMessagesByUserID(@RequestParam String filter) {
        return messageRepository.searchMessage(filter);
    }

    @PutMapping("/edit")
    public boolean editMessage(@RequestBody CreteEditMessage message) {
        return messageRepository.editMessageByOwner(message.getUserID(), message.getMessageID(), message.getNewMessage());
    }

}
