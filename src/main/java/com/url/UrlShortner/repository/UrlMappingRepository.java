package com.url.UrlShortner.repository;

import com.url.UrlShortner.model.UrlMapping;
import com.url.UrlShortner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping,Long> {
    UrlMapping findByShortUrl(String shortUrl);
    List<UrlMapping> findAllByUserId(Long userId);

    List<UrlMapping> findByUser(User user);
}
