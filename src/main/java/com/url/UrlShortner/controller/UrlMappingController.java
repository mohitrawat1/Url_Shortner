package com.url.UrlShortner.controller;

import com.url.UrlShortner.dtos.UrlMappingDto;
import com.url.UrlShortner.model.User;
import com.url.UrlShortner.service.UrlMappingService;
import com.url.UrlShortner.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/urls")
@AllArgsConstructor
public class UrlMappingController {

    private UrlMappingService urlMappingService;
    private UserService userService;


    @PostMapping("/shorten")
    @PreAuthorize(("hasRole('USER')"))
    public ResponseEntity<UrlMappingDto> createShortUrl(@RequestBody Map<String,String> request, Principal principal){
        String originalUrl = request.get("originalUrl");
        User user = userService.getUserByEmail(principal.getName());
        UrlMappingDto urlMappingDto = urlMappingService.createShortUrl(originalUrl,user);
        return ResponseEntity.ok(urlMappingDto);
    }

    @GetMapping("/myurls")
    @PreAuthorize(("hasRole('USER')"))
    public ResponseEntity<List<UrlMappingDto>> getUserUrls(Principal principal){
        User user = userService.getUserByEmail(principal.getName());
        List<UrlMappingDto> urls = urlMappingService.getUserUrl(user);
        return ResponseEntity.ok(urls);
    }
}
