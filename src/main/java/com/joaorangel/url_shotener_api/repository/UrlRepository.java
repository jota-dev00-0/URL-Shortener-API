package com.joaorangel.url_shotener_api.repository;

import com.joaorangel.url_shotener_api.entity.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<ShortenedUrl, Long> {
    Optional<ShortenedUrl> findByShortCode (String shortCode);
    boolean existsByShortCode(String shortcode);
}
