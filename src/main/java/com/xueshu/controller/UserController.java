package com.xueshu.controller;

import com.xueshu.entity.User;
import com.xueshu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        return userRepository.findById(id)
                .map(user -> {
                    String nickname = request.get("nickname");
                    String phone = request.get("phone");
                    String email = request.get("email");
                    String major = request.get("major");

                    if (nickname != null && !nickname.isEmpty()) {
                        user.setNickname(nickname);
                    }
                    if (phone != null) {
                        user.setPhone(phone);
                    }
                    if (email != null) {
                        user.setEmail(email);
                    }
                    if (major != null) {
                        user.setMajor(major);
                    }

                    userRepository.save(user);

                    response.put("success", true);
                    response.put("message", "更新成功");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.put("success", false);
                    response.put("message", "用户不存在");
                    return ResponseEntity.ok(response);
                });
    }

    @PostMapping("/change-password")
    public ResponseEntity<Map<String, Object>> changePassword(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();

        Long userId = ((Number) request.get("userId")).longValue();
        String oldPassword = (String) request.get("oldPassword");
        String newPassword = (String) request.get("newPassword");

        return userRepository.findById(userId)
                .map(user -> {
                    if (!user.getPassword().equals(oldPassword)) {
                        response.put("success", false);
                        response.put("message", "旧密码错误");
                        return ResponseEntity.ok(response);
                    }

                    user.setPassword(newPassword);
                    userRepository.save(user);

                    response.put("success", true);
                    response.put("message", "密码修改成功");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.put("success", false);
                    response.put("message", "用户不存在");
                    return ResponseEntity.ok(response);
                });
    }
}
