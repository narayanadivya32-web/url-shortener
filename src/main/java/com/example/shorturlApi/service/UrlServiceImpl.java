package com.example.shorturlApi.service;

import com.example.shorturlApi.entity.Urlentity;
import com.example.shorturlApi.repository.UrlRepository;
import com.example.shorturlApi.Base62Util;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    // ✅ Constructor injection so Spring injects the repository
    public UrlServiceImpl(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    @Override
    @Transactional
    public String shortenUrl(String originalUrl) {
        // 1️⃣ Save URL entity to generate ID
        Urlentity urlEntity = new Urlentity();
        urlEntity.setOriginalurl(originalUrl);
        urlRepository.save(urlEntity); // ID is generated here

        // 2️⃣ Convert ID to Base62 short code
        String shortCode = Base62Util.encode(urlEntity.getId());

        // 3️⃣ Update entity with short code
        urlEntity.setShortcode(shortCode);
        urlRepository.save(urlEntity); // Save again with shortCode

        // 4️⃣ Return full short URL
        return "http://short.url/" + shortCode;
    }

    @Override
    public String getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode)
                .map(Urlentity::getOriginalurl)
                .orElse(null); // Returns null if not found
    }
}