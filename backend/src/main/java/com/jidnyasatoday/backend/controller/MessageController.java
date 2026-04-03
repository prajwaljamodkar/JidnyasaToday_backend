package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.dto.SendMessageRequest;
import com.jidnyasatoday.backend.model.Message;
import com.jidnyasatoday.backend.service.MessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private static final Logger log = LoggerFactory.getLogger(MessageController.class);
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> sendMessage(
            @RequestBody SendMessageRequest request,
            Authentication authentication) {
        try {
            String fromUid = (String) authentication.getPrincipal();
            Long msgId = messageService.sendMessage(fromUid, request.getToUid(), request.getMessage());
            return ResponseEntity.ok(ApiResponse.ok("Message sent", msgId));
        } catch (Exception e) {
            log.error("Error sending message", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to send message"));
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<Message>>> getMessages(@PathVariable String userId) {
        try {
            List<Message> messages = messageService.getMessages(userId);
            return ResponseEntity.ok(ApiResponse.ok(messages));
        } catch (Exception e) {
            log.error("Error fetching messages", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch messages"));
        }
    }
}
