package com.austin.portfolio_project.utils;

public class UrlUtils {

    public boolean isValid(String url){
        return url.startsWith("http://") || url.startsWith("https://");
    }
}
