package com.example.shorturlApi.controller;

import com.example.shorturlApi.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
public class UserController {
    private final UrlService urlService;

    public UserController(UrlService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/shorten")
    public String shorten(@RequestParam String originalUrl) {
        return urlService.shortenUrl(originalUrl);
    }



    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        String originalUrl = urlService.getOriginalUrl(shortCode);
        if (originalUrl != null) {
            response.sendRedirect(originalUrl);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "URL not found!");
        }
    }
}
