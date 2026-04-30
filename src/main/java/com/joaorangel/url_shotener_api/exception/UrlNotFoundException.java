package com.joaorangel.url_shotener_api.exception;

public class UrlNotFoundException extends RuntimeException {
    public UrlNotFoundException(String message) {
        super(message);
    }
    public UrlNotFoundException (){
        super("URL not found");
    }
}
