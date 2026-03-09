package com.example.shorturlApi.service;

public interface UrlService {
    String shortenUrl(String originalUrl);
    String getOriginalUrl(String shortCode);
}
