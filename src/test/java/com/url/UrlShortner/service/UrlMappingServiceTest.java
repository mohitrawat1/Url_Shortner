package com.url.UrlShortner.service;

import com.url.UrlShortner.model.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;

class UrlMappingServiceTest {

    @Mock
    private UrlMappingService urlMappingService;

    @Test
    void getUserUrlTest( ) {
        User user = new User();
        user.setId(1L);
        user.setEmail("email@email");
        user.setUserName("userName");


    }

}