package com.joaorangel.url_shotener_api.service;

import com.joaorangel.url_shotener_api.dto.StatsResponse;
import com.joaorangel.url_shotener_api.dto.UrlRequest;
import com.joaorangel.url_shotener_api.dto.UrlResponse;
import com.joaorangel.url_shotener_api.entity.ShortenedUrl;
import com.joaorangel.url_shotener_api.exception.UrlNotFoundException;
import com.joaorangel.url_shotener_api.repository.UrlRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    @Transactional
    public UrlResponse postUrl(UrlRequest originUrl){

        String code = encode();

        ShortenedUrl url = ShortenedUrl.builder()
                .originalUrl(originUrl.getFullUrl())
                .shortCode(code)
                .build();

        urlRepository.save(url);
        UrlResponse response = new UrlResponse(code);
        return response;
    }

    public String getOriginalUrl(String code) {
        ShortenedUrl url = urlRepository.findByShortCode(code)
                .orElseThrow(() -> new UrlNotFoundException("Code not found: " + code));
        return url.getOriginalUrl();
    }


    public StatsResponse stats(String code){
        ShortenedUrl url = urlRepository.findByShortCode(code)
                .orElseThrow(() -> new UrlNotFoundException("Code not found: " + code));
        var fullUrl = url.getOriginalUrl();
        var shortCode = url.getShortCode();
        var createdAt = url.getCreatedAt();
        return new StatsResponse(fullUrl,shortCode, createdAt);
    }

    @Transactional
    public void delete(String code){
        ShortenedUrl url = urlRepository.findByShortCode(code)
                .orElseThrow(() -> new UrlNotFoundException("Code not found: " + code));
        url.setActive(false);
    }

    public Page<UrlResponse> urlPage (Pageable pageable){
        return urlRepository.findAll(pageable)
                .map(url -> new UrlResponse(url.getShortCode()));
    }

    private String encode(){
        String code;
        do {
            code = UUID.randomUUID().toString().substring(0 ,7);
        } while (urlRepository.existsByShortCode(code));
        return code;
    }

}


