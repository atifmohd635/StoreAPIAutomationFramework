package com.groceryStore.Test.Cart;

import com.groceryStore.Base.BaseTest;
import com.groceryStore.EndPoints.APIConstant;
import com.groceryStore.Pojos.Response.RespPOJOCreateACart;
import com.groceryStore.Pojos.Response.RespPOJOForGettingCreatedCart;
import com.groceryStore.Pojos.Response.RespPOJOOfItems;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.Reporter;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Random;

public class CreateACartThenGetIt extends BaseTest {

    @Test(groups = "cartCreated", priority = 1)
    @Description("Verify that new cart is created.")
    @Owner("Atif")
    public void TestToCreateCart(ITestContext iTestContext){

        requestSpecification.basePath(APIConstant.createACart);
        response=RestAssured.given(requestSpecification).when().post();
        validatableResponse=response.then();

        validatableResponse.statusCode(201);

        RespPOJOCreateACart respPOJOCreateACart=payloadManager.getResponseOfTestToCreateCart(response.asString());
        Assert.assertTrue(respPOJOCreateACart.isCreated());
        APIConstant.createdCartID=respPOJOCreateACart.getCartId();
        assertActions.verifyStringKeyIsNotNull(respPOJOCreateACart.getCartId(), "Verify that CartID is not null");
        iTestContext.setAttribute("CreatedCartID", respPOJOCreateACart.getCartId());

        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        context.getSuite().setAttribute("CreatedCartIDGlobalVariable", respPOJOCreateACart.getCartId());
    }
    @Test(priority = 2)
    public void TesToGetTheCreatedCart(ITestContext iTestContext){
        String cartID=(String) iTestContext.getAttribute("CreatedCartID");
        String pathToGetCreatedCart=APIConstant.createACart+cartID;
        requestSpecification.basePath(pathToGetCreatedCart);
        response  =RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(200);
         RespPOJOForGettingCreatedCart respPOJOForGettingCreatedCart =payloadManager.getResponseOfTesToGetTheCreatedCart(response.asString());
         String cartCreatedAT=respPOJOForGettingCreatedCart.getCreated();
         assertActions.verifyStringKeyIsNotNull(cartCreatedAT,"verify that cart is created successfully");
    }

    @Test(priority = 3)
    public void TesToGetTheCartWithIncorrectCartID(ITestContext iTestContext){
        String cartID=(String) iTestContext.getAttribute("CreatedCartID");
        Random random=new Random();
        int num=random.nextInt(100)+1;
        String pathToGetCreatedCart=APIConstant.createACart+cartID+num;
        requestSpecification.basePath(pathToGetCreatedCart);
        response  =RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(404);
    }

}
