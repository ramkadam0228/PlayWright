package com.example.playwright;

import com.microsoft.playwright.*;
import org.springframework.stereotype.Service;

@Service
public class playwrightSetUp {

//    public static void main(String[] args) throws InterruptedException {


    public void setUp() throws InterruptedException {


        Playwright playwright = Playwright.create();

        BrowserType.LaunchOptions lp = new BrowserType.LaunchOptions();
        lp.setChannel("chrome");
        lp.setHeadless(false);

        Browser browser = playwright.chromium().launch(lp);
        Page page = browser.newPage();
        page.navigate("https://www.google.co.in");
        System.out.println(page.title());
        System.out.println(page.url());


        synchronized (page) {
            page.wait(10000 ); // ✅ Safe
        }


        browser.close();
        playwright.close();

    }


}
