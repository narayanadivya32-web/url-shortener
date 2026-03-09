package com.example.shorturlApi.repository;

import com.example.shorturlApi.entity.Urlentity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Urlentity,Long> {

    Optional<Urlentity> findByShortCode(String shortCode);
}
