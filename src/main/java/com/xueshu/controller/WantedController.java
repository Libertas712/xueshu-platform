package com.xueshu.controller;

import com.xueshu.entity.Wanted;
import com.xueshu.repository.WantedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wanted")
public class WantedController {

    @Autowired
    private WantedRepository wantedRepository;

    @GetMapping
    public List<Wanted> getAllWanted(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String keyword) {
        
        if (keyword != null && !keyword.isEmpty()) {
            return wantedRepository.searchByKeyword(keyword);
        }
        
        if (category != null && !category.isEmpty()) {
            return wantedRepository.findByCategoryAndStatusOrderByCreatedAtDesc(category, 1);
        }
        
        if (major != null && !major.isEmpty()) {
            return wantedRepository.findByMajorAndStatusOrderByCreatedAtDesc(major, 1);
        }
        
        return wantedRepository.findByStatusOrderByCreatedAtDesc(1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Wanted> getWantedById(@PathVariable Long id) {
        return wantedRepository.findById(id)
                .map(wanted -> {
                    wanted.setViewCount(wanted.getViewCount() + 1);
                    wantedRepository.save(wanted);
                    return ResponseEntity.ok(wanted);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Wanted>> getWantedByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(wantedRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createWanted(@RequestBody Wanted wanted) {
        Map<String, Object> response = new HashMap<>();
        
        if (wanted.getTitle() == null || wanted.getTitle().isEmpty()) {
            response.put("success", false);
            response.put("message", "书名不能为空");
            return ResponseEntity.ok(response);
        }
        
        wanted.setStatus(1);
        wanted.setViewCount(0);
        Wanted saved = wantedRepository.save(wanted);
        
        response.put("success", true);
        response.put("message", "发布成功");
        response.put("data", saved);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Wanted> updateWanted(@PathVariable Long id, @RequestBody Wanted wanted) {
        return wantedRepository.findById(id)
                .map(existing -> {
                    if (wanted.getTitle() != null) existing.setTitle(wanted.getTitle());
                    if (wanted.getAuthor() != null) existing.setAuthor(wanted.getAuthor());
                    if (wanted.getIsbn() != null) existing.setIsbn(wanted.getIsbn());
                    if (wanted.getCategory() != null) existing.setCategory(wanted.getCategory());
                    if (wanted.getMajor() != null) existing.setMajor(wanted.getMajor());
                    if (wanted.getGrade() != null) existing.setGrade(wanted.getGrade());
                    if (wanted.getDescription() != null) existing.setDescription(wanted.getDescription());
                    if (wanted.getMaxPrice() != null) existing.setMaxPrice(wanted.getMaxPrice());
                    return ResponseEntity.ok(wantedRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteWanted(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        if (wantedRepository.existsById(id)) {
            wantedRepository.deleteById(id);
            response.put("success", true);
            response.put("message", "删除成功");
            return ResponseEntity.ok(response);
        }
        
        response.put("success", false);
        response.put("message", "求购信息不存在");
        return ResponseEntity.ok(response);
    }
}
