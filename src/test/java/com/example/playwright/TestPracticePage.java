package com.example.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.After;
import org.junit.Before;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;


@SpringJUnitConfig(classes = {TestConfig.class})
@TestPropertySource("classpath:application-qa.properties")
@Component
public class TestPracticePage {

    private final Playwright playwright;
    private final Browser browser;
    private final BrowserContext browserContext;
    private final Page page;


    @Autowired
    public TestPracticePage(Playwright playwright, Browser browser, BrowserContext browserContext, Page page) {
        this.playwright = playwright;
        this.browser = browser;
        this.browserContext = browserContext;
        this.page = page;
    }

    @Value("${RsAcademy}")
    private String link;

    @Autowired
    RSPracticePage rpp;

    @Autowired
    RSPracticePage2 rpp2;
    @BeforeEach
    public void launchBrowser() {

        page.navigate(link);
        System.out.println(page.title());
        System.out.println(page.url());

    }

    @AfterAll
    static void tearDown() {
        System.out.println("==============Tear down method =========");
//        page.close();
    }

    @Test
    public void checkRadioButton() throws InterruptedException {
        rpp.clickOnRadioButton("radio2");
    }

    @Test
    public void checkfillCountry() {
        rpp.fillCountry("INDIA");
    }

    @Test
    public void testDropDown() {
        rpp.selectDropDown("option2");
    }

//    @Test
//    public void TestCheckBox() {
//        rpp2.selectCheckBox("Option3");
//
//    }


}
