package com.example.playwright;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;

import com.microsoft.playwright.options.RequestOptions;
import org.junit.Assert;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

@SpringJUnitConfig(classes = {PlayWrightAPISetup.class})
@SpringBootTest
@TestPropertySource("classpath:application-qa.properties")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestPlayWriteAPI {

    private String key1 = "x-pagination-limit";

    private APIResponse apiResponse;
    private APIRequestContext apiRequestContext;

    @Autowired
    PlayWrightAPISetup playWrightAPISetup;

    @Value("${url}")
    private String url;

@BeforeEach
@Test
    public void test_Api_StatusCode() {
        System.out.println( "&&&&&&&&&&&&&&   " + url + "   &&&&&&&&&&&&&" );
        apiRequestContext = playWrightAPISetup.apiSetUp();
        apiResponse = playWrightAPISetup.apiSetUp().get(url);
        int sc = apiResponse.status();
        System.out.println("************ I am in API Test Status code =" + sc);
        System.out.println(Arrays.toString(apiResponse.body()));
        System.out.println("============================================");
        System.out.println(apiResponse.headers());
        System.out.println("============================================");
        System.out.println(apiResponse.headersArray());
//        Assert.hasText(apiResponse.headers().containsValue("application/json; charset=utf-8"));
        Assertions.assertEquals("application/json; charset=utf-8", apiResponse.headers().get("content-type"), "Object should Match");

    }



    @Test
    @Order(2)
    public void test_api_response_body() throws IOException {
//        apiResponse = playWrightAPISetup.apiSetUp().get(url);
//        int sc = apiResponse.status();
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(apiResponse.body());
        String json = jsonNode.toPrettyString();
        System.out.println("----------------------------------------------");
        System.out.println(json);
        System.out.println("----------------------------------------------");
        Map<String, String> headers = apiResponse.headers();
        for (Map.Entry<String, String> header : headers.entrySet()) {
            System.out.println(" ****** Key is  " + header.getKey() + " Value is ***** " + header.getValue());
            if (header.getKey().equals(key1)) {
                System.out.println("Test Passed --> " + header.getValue() );
            }
        }


    }

    @Test
    @Order(3)
    public void getSpecificUserAPITest(){
//        apiRequestContext = playWrightAPISetup.apiSetUp();
        apiResponse = apiRequestContext.get(url, RequestOptions.create()
                .setQueryParam("id", 856168)
                .setQueryParam("Status", "inactive"));
        System.out.println(apiResponse.statusText());
        Assertions.assertEquals(apiResponse.status(),200,"API Response code is not Matching");


    }

}
