package com.xueshu.controller;

import com.xueshu.entity.Book;
import com.xueshu.entity.Collection;
import com.xueshu.repository.BookRepository;
import com.xueshu.repository.CollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    @Autowired
    private CollectionRepository collectionRepository;

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Book>> getUserCollections(@PathVariable Long userId) {
        List<Collection> collections = collectionRepository.findByUserIdOrderByCreatedAtDesc(userId);
        List<Long> bookIds = collections.stream()
                .map(Collection::getBookId)
                .collect(Collectors.toList());
        
        List<Book> books = bookRepository.findAllById(bookIds);
        return ResponseEntity.ok(books);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> addCollection(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        Long bookId = request.get("bookId");

        Map<String, Object> response = new HashMap<>();

        if (collectionRepository.existsByUserIdAndBookId(userId, bookId)) {
            response.put("success", false);
            response.put("message", "已收藏");
            return ResponseEntity.ok(response);
        }

        Collection collection = new Collection();
        collection.setUserId(userId);
        collection.setBookId(bookId);
        collectionRepository.save(collection);

        response.put("success", true);
        response.put("message", "收藏成功");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> removeCollection(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        Long bookId = request.get("bookId");

        Map<String, Object> response = new HashMap<>();

        if (!collectionRepository.existsByUserIdAndBookId(userId, bookId)) {
            response.put("success", false);
            response.put("message", "未收藏");
            return ResponseEntity.ok(response);
        }

        collectionRepository.deleteByUserIdAndBookId(userId, bookId);

        response.put("success", true);
        response.put("message", "取消收藏成功");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/check")
    public ResponseEntity<Map<String, Boolean>> checkCollection(
            @RequestParam Long userId,
            @RequestParam Long bookId) {
        
        boolean exists = collectionRepository.existsByUserIdAndBookId(userId, bookId);
        Map<String, Boolean> response = new HashMap<>();
        response.put("collected", exists);
        return ResponseEntity.ok(response);
    }
}
