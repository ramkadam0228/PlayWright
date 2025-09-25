package com.example.playwright;

import com.microsoft.playwright.APIResponse;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.util.Assert;

import java.util.Arrays;

@SpringJUnitConfig(classes = {PlayWrightAPISetup.class})
public class TestPlayWriteAPI {

    @Autowired
    PlayWrightAPISetup playWrightAPISetup;

//    @Test
    public void test_api(){
//        APIRequestContext apiRequestContext = playWrightAPISetUp.apiSetUp();
        APIResponse apiResponse = playWrightAPISetup.apiSetUp().get("https://gorest.co.in/public/v2/users");
        int sc = apiResponse.status();
        System.out.println("************ I am in API Test Status code =" + sc);
        System.out.println(Arrays.toString(apiResponse.body()));
        System.out.println("============================================");
        System.out.println(apiResponse.headers());
        System.out.println("============================================");
        System.out.println(apiResponse.headersArray());
//        Assert.hasText(apiResponse.headers().containsValue("application/json; charset=utf-8"));
       Assertions.assertEquals("application/json; charset=utf-8", apiResponse.headers().get("content-type"),"Object should Match");

    }

}
