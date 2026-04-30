package com.joaorangel.url_shotener_api.controller;

import com.joaorangel.url_shotener_api.dto.StatsResponse;
import com.joaorangel.url_shotener_api.dto.UrlResponse;
import com.joaorangel.url_shotener_api.service.UrlService;
import com.joaorangel.url_shotener_api.dto.UrlRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")
public class UrlController {

    @Autowired
    private UrlService urlService;


    @PostMapping
    public ResponseEntity<UrlResponse> sendUrl (@RequestBody UrlRequest urlRequest){
        UrlResponse response =  urlService.postUrl(urlRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/r/{code}")
    public ResponseEntity<UrlResponse> redirectUrl (@PathVariable String code){
        String fullUrl = urlService.getOriginalUrl(code);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(fullUrl))
                .build();
    }

    @GetMapping("/{code}/stats")
    public ResponseEntity<StatsResponse> stats (@PathVariable String code){
        StatsResponse response = urlService.stats(code);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete (@PathVariable String code){
        urlService.delete(code);
        return ResponseEntity.noContent().build();
    }

    @GetMapping()
    public ResponseEntity<Page<UrlResponse>> listAll (Pageable pageable){
        return ResponseEntity.ok(urlService.urlPage(pageable));
    }
}
