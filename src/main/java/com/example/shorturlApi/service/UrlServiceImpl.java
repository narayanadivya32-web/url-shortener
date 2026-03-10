package com.example.shorturlApi.service;

import com.example.shorturlApi.entity.Urlentity;
import com.example.shorturlApi.repository.UrlRepository;
import com.example.shorturlApi.Base62Util;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    public UrlServiceImpl(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    @Override
    @Transactional
    public String shortenUrl(String originalUrl) {

        // 1️⃣ Create entity
        Urlentity urlEntity = new Urlentity();
        urlEntity.setOriginalurl(originalUrl);

        // TEMP value so DB doesn't reject NULL
        urlEntity.setShortcode("temp");

        // 2️⃣ Save to generate ID
        urlRepository.save(urlEntity);

        // 3️⃣ Generate Base62 code
        String shortCode = Base62Util.encode(urlEntity.getId());

        // 4️⃣ Update shortCode
        urlEntity.setShortcode(shortCode);
        urlRepository.save(urlEntity);

        // 5️⃣ Return short URL
        return "http://localhost:8080/" + shortCode;
    }

    @Override
    public String getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode)
                .map(Urlentity::getOriginalurl)
                .orElse(null);
    }
}