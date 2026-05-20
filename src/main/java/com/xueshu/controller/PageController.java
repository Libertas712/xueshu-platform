package com.xueshu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    @GetMapping("/profile")
    public String profile() {
        return "forward:/profile.html";
    }

    @GetMapping("/publish")
    public String publish() {
        return "forward:/publish.html";
    }

    @GetMapping("/messages")
    public String messages() {
        return "forward:/messages.html";
    }

    @GetMapping("/auth")
    public String auth() {
        return "forward:/xueshu_auth.html";
    }
}
