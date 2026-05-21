package com.xueshu.controller;

import com.xueshu.entity.Book;
import com.xueshu.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<Book> getAllBooks(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long currentUserId) {
        
        if (keyword != null && !keyword.isEmpty()) {
            if (currentUserId != null) {
                return bookRepository.searchByKeywordExcludeUser(keyword, currentUserId);
            }
            return bookRepository.searchByKeyword(keyword);
        }
        
        if (category != null && !category.isEmpty()) {
            return bookRepository.findByCategoryAndStatusOrderByCreatedAtDesc(category, 1);
        }
        
        if (major != null && !major.isEmpty()) {
            return bookRepository.findByMajorAndStatusOrderByCreatedAtDesc(major, 1);
        }
        
        if (currentUserId != null) {
            return bookRepository.findByStatusExcludeUserOrderByCreatedAtDesc(currentUserId);
        }
        
        return bookRepository.findByStatusOrderByCreatedAtDesc(1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> {
                    book.setViewCount(book.getViewCount() + 1);
                    bookRepository.save(book);
                    return ResponseEntity.ok(book);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Book>> getBooksByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(bookRepository.findBySellerIdOrderByCreatedAtDesc(userId));
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookRepository.findById(id)
                .map(existingBook -> {
                    if (book.getTitle() != null) existingBook.setTitle(book.getTitle());
                    if (book.getAuthor() != null) existingBook.setAuthor(book.getAuthor());
                    if (book.getPrice() != null) existingBook.setPrice(book.getPrice());
                    if (book.getOriginalPrice() != null) existingBook.setOriginalPrice(book.getOriginalPrice());
                    if (book.getDescription() != null) existingBook.setDescription(book.getDescription());
                    if (book.getCondition() != null) existingBook.setCondition(book.getCondition());
                    if (book.getStatus() != null) existingBook.setStatus(book.getStatus());
                    return ResponseEntity.ok(bookRepository.save(existingBook));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBook(@PathVariable Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "删除成功");
            return ResponseEntity.ok(response);
        }
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", "图书不存在");
        return ResponseEntity.ok(response);
    }
}
