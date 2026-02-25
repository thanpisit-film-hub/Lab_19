package com.example.lab19.Repository;

import com.example.lab19.Model.MessageModel;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    List<MessageModel> getMessages();
    boolean sendMessage(UUID userId, String message);
    boolean deleteMessage(UUID userId, UUID messageId);
    MessageModel getMessageById(UUID messageId);
    List<MessageModel> searchMessage(String filter);
    boolean editMessageByOwner(UUID userId, UUID messageId, String newMessage);
}
