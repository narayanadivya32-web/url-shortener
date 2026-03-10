package com.example.shorturlApi.entity;

import jakarta.persistence.*;

@Entity
public class Urlentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_url")
    private String originalurl;

    @Column(name = "short_code")
    private String shortCode;

    public Long getId() {
        return id;
    }

    public String getOriginalurl() {
        return originalurl;
    }

    public void setOriginalurl(String originalurl) {
        this.originalurl = originalurl;
    }

    public String getShortcode() {
        return shortCode;
    }

    public void setShortcode(String shortCode) {
        this.shortCode = shortCode;
    }
}