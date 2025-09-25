package com.example.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RSPracticePage2 {


    public RSPracticePage2(Page page) {
        this.page = page;

    }

    private final Page page;


    public void selectCheckBox(String cb) {
        switch (cb) {
            case "Option1":
                page.locator("xpath=//input[@id='checkBoxOption1']").check();
                System.out.println("===Check Box1 selected ====");
                break;
            case "Option2":
                page.locator("xpath=//input[@id='checkBoxOption2']").check();
                System.out.println("===Check Box2 selected ====");
                break;
            case "Option3":
                page.locator("xpath=//input[@id='checkBoxOption3']").check();
                System.out.println("===Check Box3 selected ====");
                break;
        }

    }

}
