package com.url.UrlShortner.service;

import com.url.UrlShortner.dtos.UrlMappingDto;
import com.url.UrlShortner.model.UrlMapping;
import com.url.UrlShortner.model.User;
import com.url.UrlShortner.repository.UrlMappingRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@AllArgsConstructor
public class UrlMappingService {
    private UrlMappingRepository urlMappingRepository;

    public UrlMappingDto createShortUrl(String originalUrl, User user) {
        String shortUrl = generateUrl();
        UrlMapping urlMapping = new UrlMapping();
        urlMapping.setOriginalUrl(originalUrl);
        urlMapping.setUser(user);
        urlMapping.setCreatedAt(LocalDateTime.now());
        urlMapping.setShortUrl(shortUrl);
        UrlMapping savedUrlMapping = urlMappingRepository.save(urlMapping);
        return converter(savedUrlMapping);
    }

    private UrlMappingDto converter(UrlMapping urlMapping) {
        UrlMappingDto urlMappingDto = new UrlMappingDto();
        urlMappingDto.setId(urlMapping.getId());
        urlMappingDto.setOriginalUrl(urlMapping.getOriginalUrl());
        urlMappingDto.setShortUrl(urlMapping.getShortUrl());
        urlMappingDto.setCreatedAt(urlMapping.getCreatedAt());
        urlMappingDto.setClickCount(urlMapping.getClickCount());
        urlMappingDto.setUserName(urlMapping.getUser().getUserName());
        return urlMappingDto;
    }

    private String generateUrl() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }
        return sb.toString();
    }

    public List<UrlMappingDto> getUserUrl(User user) {
        return urlMappingRepository.findByUser(user).stream()
                .map(this::converter)
                .toList();
    }
}
