package com.example.playwright;

import com.microsoft.playwright.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("com.example.playwright")
public class TestConfig {

    //    @Bean
//    public PlayWrightAPISetup playWrightAPISetup() {
//        return new PlayWrightAPISetup();
//    }

    @Bean
    public Playwright playwright() {
        return Playwright.create();

    }
    @Bean
    public Browser browser(Playwright playwright) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));

    }
    @Bean
    public BrowserContext browserContext(Browser browser) {
        return browser.newContext();
    }
    @Bean
//    @Scope("Singleton")
    public Page page(BrowserContext browserContext) {
        return browserContext.newPage();
    }
}
