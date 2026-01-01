package com.groceryStore.Test.Status;

import com.groceryStore.Base.BaseTest;
import com.groceryStore.EndPoints.APIConstant;
import com.groceryStore.Pojos.Response.Status;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class VerifyStatus extends BaseTest {
    @Test(groups = "reg")
    @Owner("Atif")
    @Description("verify that status of site is UP")
    public void verifyStatusOfSite(){
        requestSpecification.basePath(APIConstant.status);
        response=RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(200);
        Status status= payloadManager.getResponseOfStatus(response.asString());
        System.out.println(">>"+status.getStatus());
        assertActions.verifyResponseBodyAsString(status.getStatus(), APIConstant.expectedStatusResponse, "verify that status of site is UP");
    }
}
