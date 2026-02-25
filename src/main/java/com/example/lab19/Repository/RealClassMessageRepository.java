package com.example.lab19.Repository;

import com.example.lab19.Model.MessageModel;
import com.example.lab19.Model.UserModel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RealClassMessageRepository implements  MessageRepository {

    private final List<MessageModel> messages = new ArrayList<>();
    private final RealClassUserRepository userRepository;

    @Override
    public List<MessageModel> getMessages() {
        return messages;
    }

    @Override
    public boolean sendMessage(UUID userId, String message) {
        UserModel user = userRepository.getUserById(userId);
        if (user == null || message == null) {
            return false;
        }
        MessageModel Prototype = new MessageModel(UUID.randomUUID(), user, message, false);
        messages.add(Prototype);
        return true;
    }

    @Override
    public boolean deleteMessage(UUID userId, UUID messageId) {
        UserModel user = userRepository.getUserById(userId);
        if (user == null) {return false;}
        MessageModel message = getMessageById(messageId);
        if (message == null) {return false;}
        if(!message.getUser().getUserID().equals(userId)) {
            return false;
        }
        message.setDeleted(true);
        return true;
    }

    @Override
    public MessageModel getMessageById(UUID messageId) {
        for(MessageModel message: messages) {
            if(message.getMessageID().equals(messageId)) {
                return message;
            }
        }
        return null;
    }

    @Override
    public List<MessageModel> searchMessage(String filter) {
        List<MessageModel> founded = new ArrayList<>();
        for(MessageModel message: messages) {
            if(!message.isDeleted() && message.getMessage().toLowerCase().contains(filter.toLowerCase())) {
                founded.add(message);
            }
        }
        return founded;
    }

    @Override
    public boolean editMessageByOwner(UUID userId, UUID messageId, String newMessage) {
        MessageModel message = getMessageById(messageId);
        if (message == null) {return false;}
        if (message.isDeleted() || !message.getUser().getUserID().equals(userId)) {
            return false;
        }
        message.setMessage(newMessage);
        return true;
    }


}
