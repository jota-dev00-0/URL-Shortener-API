package com.joaorangel.url_shotener_api.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StatsResponse {
    String originUrl;
    String code;
    LocalDateTime dateTime;

    public StatsResponse(String originUrl, String code, LocalDateTime dateTime) {
        this.originUrl = originUrl;
        this.code = code;
        this.dateTime = dateTime;
    }
}
