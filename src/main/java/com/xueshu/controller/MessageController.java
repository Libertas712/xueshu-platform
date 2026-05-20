package com.xueshu.controller;

import com.xueshu.entity.Message;
import com.xueshu.entity.User;
import com.xueshu.repository.MessageRepository;
import com.xueshu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/conversation/{userId}/{otherId}")
    @Transactional
    public ResponseEntity<List<Message>> getConversation(@PathVariable Long userId, @PathVariable Long otherId) {
        List<Message> messages = messageRepository.findConversation(userId, otherId);
        messages.forEach(m -> m.setIsRead(1));
        messageRepository.saveAll(messages);
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/conversations/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getConversations(@PathVariable Long userId) {
        List<Long> userIds = messageRepository.findConversationUsers(userId);
        List<Map<String, Object>> result = userIds.stream()
                .map(id -> {
                    Map<String, Object> item = new HashMap<>();
                    userRepository.findById(id).ifPresent(user -> {
                        item.put("user", user);
                    });
                    long unreadCount = messageRepository.countByToUserIdAndIsReadAndIsDeleted(userId, 0, 0);
                    item.put("unreadCount", unreadCount);
                    return item;
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<Message> sendMessage(@RequestBody Message message) {
        return ResponseEntity.ok(messageRepository.save(message));
    }

    @GetMapping("/unread/{userId}")
    public ResponseEntity<Map<String, Object>> getUnreadCount(@PathVariable Long userId) {
        long count = messageRepository.countByToUserIdAndIsReadAndIsDeleted(userId, 0, 0);
        Map<String, Object> result = new HashMap<>();
        result.put("count", count);
        return ResponseEntity.ok(result);
    }
}