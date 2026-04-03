package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Message;
import com.jidnyasatoday.backend.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    /**
     * Send a message from one user to another.
     * Returns the message ID.
     */
    public Long sendMessage(String fromUid, String toUid, String messageText) {
        Message msg = new Message();
        msg.setFromUid(fromUid);
        msg.setToUid(toUid);
        msg.setMessage(messageText);
        msg.setType("parent-teacher");
        msg.setReadStatus(false);

        Message saved = messageRepository.save(msg);
        return saved.getId();
    }

    /**
     * Get messages sent by a user from PostgreSQL.
     */
    public List<Message> getMessages(String userId) {
        return messageRepository.findByFromUidOrderByCreatedAtDesc(userId);
    }
}
