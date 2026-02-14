package com.austin.portfolio_project.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.austin.portfolio_project.dto.ShortUrlRequestDto;
import com.austin.portfolio_project.servive.UrlService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class UrlController {

    private UrlService service;
    
    @PostMapping
    public String shortUrl(ShortUrlRequestDto url){
        return service.shortUrl(url);
    }
}
