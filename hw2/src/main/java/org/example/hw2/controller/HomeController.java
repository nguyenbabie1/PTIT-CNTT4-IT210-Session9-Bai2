package org.example.hw2.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {

        model.addAttribute("guestName", guestName);

        return "home";
    }

    @PostMapping("/save-name")
    public String saveName(
            @RequestParam("name") String name,
            HttpServletResponse response
    ) {

        Cookie cookie = new Cookie("guest_name", name);

        cookie.setMaxAge(60 * 60 * 24 * 30);

        cookie.setPath("/");

        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/";
    }
}