package com.example.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RSPracticePage {
    private final Page page;
    private final Locator radio1;
    private final Locator radio2;
    private final Locator radio3;

    private final Locator country;
    private final String DDselector = "xpath=//select[@id='dropdown-class-example']";


    public RSPracticePage(Page page) {
        this.page = page;
        this.radio1 = page.getByText("radio1");
        this.radio2 = page.getByText("radio2");
        this.radio3 = page.getByText("radio3");

        this.country = page.locator("#autocomplete");

//        this.DDselector = page.locator("xpath=//select[@id='dropdown-class-example']");

    }

    public void clickOnRadioButton(String rb) {
        switch (rb) {
            case "radio1":
                radio1.click();
                System.out.println("==========radio1 is clicked =====");
                break;
            case "radio2":
                radio2.click();
                System.out.println("==========radio2 is clicked =====");
                break;
            case "radio3":
                radio3.click();
                System.out.println("==========radio3 is clicked =====");
                break;
        }
    }

    public void fillCountry(String cnty) {
        System.out.println("Country has been Entered");
        country.fill(cnty);


    }

    public void selectDropDown(String option) {
        System.out.println("================== Option selected is ==========" + option);
        page.selectOption(DDselector, option);

    }



}


