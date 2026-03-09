package com.example.shorturlApi.entity;


import jakarta.persistence.*;

@Entity
@Table(name="urls")
public class Urlentity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false ,unique = true)
    private String shortcode;

    @Column(nullable = false ,length = 2048)
    private String originalurl;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getShortcode() {
        return shortcode;
    }

    public void setShortcode(String shortcode) {
        this.shortcode = shortcode;
    }

    public String getOriginalurl() {
        return originalurl;
    }

    public void setOriginalurl(String originalurl) {
        this.originalurl = originalurl;
    }


}
