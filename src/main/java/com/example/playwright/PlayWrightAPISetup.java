package com.example.playwright;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Component
@Configuration
public class PlayWrightAPISetup {

    Playwright playwright;
    APIRequest apiRequest;
    APIRequestContext apiRequestContext;

    @Bean
    public APIRequestContext apiSetUp() {
        playwright = Playwright.create();
        apiRequest = playwright.request();
        apiRequestContext = apiRequest.newContext();
        return apiRequestContext;
    }
}
