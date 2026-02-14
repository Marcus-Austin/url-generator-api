package com.austin.portfolio_project.servive;
import org.springframework.stereotype.Service;

import com.austin.portfolio_project.dto.ShortUrlRequestDto;
import com.austin.portfolio_project.dto.ShortUrlResponseDto;
import com.austin.portfolio_project.entity.UrlEntity;
import com.austin.portfolio_project.repository.UrlRepository;
import com.austin.portfolio_project.utils.UrlUtils;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor    
public class UrlService {

    private UrlUtils utils;

    private UrlRepository repository;

    public String shortUrl (ShortUrlRequestDto requestDto){
        String url = requestDto.getUrl();
        boolean invalid = utils.isValid(url);
        if(invalid){
            throw new IllegalArgumentException("Invalid URL");
        }
        String shortCode = "TODO";
        UrlEntity entity = new UrlEntity();
        entity.setMainUrl(url);
        entity.setShortCode(shortCode);
        repository.save(entity);
        ShortUrlResponseDto responseDto = ShortUrlResponseDto.builder().shortCode(shortCode).build();
        return responseDto.getShortCode();

    }
}
