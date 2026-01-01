package com.groceryStore.Base;

import com.groceryStore.Assert.AssertActions;
import com.groceryStore.EndPoints.APIConstant;
import com.groceryStore.Modules.PayloadManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest {
    public RequestSpecification requestSpecification;
    public ValidatableResponse validatableResponse;
    public Response response;
    public PayloadManager payloadManager;
    public AssertActions assertActions;

    @BeforeTest
    public void setUp(){
        System.out.println("Starting of Test!");
        payloadManager =new PayloadManager();
        assertActions=new AssertActions();
        requestSpecification= RestAssured.given();
        requestSpecification.baseUri(APIConstant.BaseURL);


    }
    @AfterTest
    public void tearDown(){
        System.out.println("Finished the Test!");

    }

}
