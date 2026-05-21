package com.xueshu.controller;

import com.xueshu.entity.Book;
import com.xueshu.entity.Message;
import com.xueshu.entity.User;
import com.xueshu.repository.BookRepository;
import com.xueshu.repository.MessageRepository;
import com.xueshu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/conversations/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getConversations(@PathVariable Long userId) {
        List<Long> contactUserIds = messageRepository.findContactUserIds(userId);
        
        List<Map<String, Object>> conversations = new ArrayList<>();
        
        for (Long contactId : contactUserIds) {
            Optional<User> userOpt = userRepository.findById(contactId);
            if (userOpt.isEmpty()) continue;
            
            User contact = userOpt.get();
            Integer unreadCount = messageRepository.countUnreadFromUser(userId, contactId);
            
            List<Message> messages = messageRepository.findConversation(userId, contactId);
            Message lastMessage = messages.isEmpty() ? null : messages.get(messages.size() - 1);
            
            Long bookId = lastMessage != null ? lastMessage.getBookId() : null;
            String bookTitle = "";
            if (bookId != null) {
                Optional<Book> bookOpt = bookRepository.findById(bookId);
                if (bookOpt.isPresent()) {
                    bookTitle = bookOpt.get().getTitle();
                }
            }
            
            Map<String, Object> conv = new HashMap<>();
            conv.put("userId", contact.getId());
            conv.put("nickname", contact.getNickname());
            conv.put("avatar", "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100");
            conv.put("lastMessage", lastMessage != null ? lastMessage.getContent() : "");
            conv.put("lastMessageTime", lastMessage != null ? lastMessage.getCreatedAt() : null);
            conv.put("unreadCount", unreadCount);
            conv.put("bookTitle", bookTitle);
            conv.put("bookId", bookId);
            
            conversations.add(conv);
        }
        
        conversations.sort((a, b) -> {
            Object timeA = a.get("lastMessageTime");
            Object timeB = b.get("lastMessageTime");
            if (timeA == null) return 1;
            if (timeB == null) return -1;
            return ((java.time.LocalDateTime) timeB).compareTo((java.time.LocalDateTime) timeA);
        });
        
        return ResponseEntity.ok(conversations);
    }

    @GetMapping("/conversation/{otherUserId}")
    public ResponseEntity<Map<String, Object>> getConversationDetail(
            @RequestParam Long userId,
            @PathVariable Long otherUserId) {
        
        Optional<User> userOpt = userRepository.findById(otherUserId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        User otherUser = userOpt.get();
        List<Message> messages = messageRepository.findConversation(userId, otherUserId);
        
        for (Message message : messages) {
            if (message.getReceiverId().equals(userId) && !message.getIsRead()) {
                message.setIsRead(true);
                messageRepository.save(message);
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("userId", otherUser.getId());
        result.put("nickname", otherUser.getNickname());
        result.put("avatar", "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100");
        result.put("messages", messages);
        
        return ResponseEntity.ok(result);
    }

    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendMessage(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        
        Long senderId = ((Number) request.get("senderId")).longValue();
        Long receiverId = ((Number) request.get("receiverId")).longValue();
        String content = (String) request.get("content");
        Long bookId = request.get("bookId") != null ? ((Number) request.get("bookId")).longValue() : null;
        
        if (content == null || content.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "消息内容不能为空");
            return ResponseEntity.ok(response);
        }
        
        Message message = new Message();
        message.setSenderId(senderId);
        message.setReceiverId(receiverId);
        message.setContent(content);
        message.setBookId(bookId);
        message.setIsRead(false);
        
        messageRepository.save(message);
        
        response.put("success", true);
        response.put("message", message);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/unread-count/{userId}")
    public ResponseEntity<Map<String, Object>> getUnreadCount(@PathVariable Long userId) {
        Integer count = messageRepository.countUnreadMessages(userId);
        Map<String, Object> response = new HashMap<>();
        response.put("count", count != null ? count : 0);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/mark-read")
    public ResponseEntity<Map<String, Object>> markAsRead(@RequestBody Map<String, Object> request) {
        Long userId = ((Number) request.get("userId")).longValue();
        Long otherUserId = ((Number) request.get("otherUserId")).longValue();
        
        List<Message> messages = messageRepository.findConversation(userId, otherUserId);
        for (Message message : messages) {
            if (message.getReceiverId().equals(userId) && !message.getIsRead()) {
                message.setIsRead(true);
                messageRepository.save(message);
            }
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        return ResponseEntity.ok(response);
    }
}
