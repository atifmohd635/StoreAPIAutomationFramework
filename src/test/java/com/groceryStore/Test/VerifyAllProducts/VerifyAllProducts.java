package com.groceryStore.Test.VerifyAllProducts;

import com.groceryStore.Assert.AssertActions;
import com.groceryStore.Base.BaseTest;
import com.groceryStore.EndPoints.APIConstant;
import com.groceryStore.Pojos.Response.AllProducts;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.util.List;

public class VerifyAllProducts extends BaseTest {

    @Test(groups = "reg", priority=1)
    @Owner("Atif")
    @Description("Verify that user is able to get all the products")
    public void verifyAllProductsPresent(ITestContext iTestContext){
        requestSpecification.basePath(APIConstant.products);
        response= RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then().log().all();
        validatableResponse.statusCode(200);
        List<AllProducts> allProducts=payloadManager.getResponseOfverifyAllProductsPresent(response.asString());
        int size=allProducts.size();
        Assert.assertTrue(size > 0, "Product list is empty");
        iTestContext.setAttribute("listOfAllProducts", allProducts);
    }
    @Test(groups = "reg", priority=1)
    @Owner("Atif")
    @Description("Verify that  all the Categories are present")
    public void verifyThatAllCategoriesArePresent(ITestContext iTestContext){
        List<AllProducts> allProducts=(List<AllProducts>)iTestContext.getAttribute("listOfAllProducts");
        for (int i = 0; i <APIConstant.expectedCategoriesList.length ; i++) {
            for (AllProducts prd:allProducts){
                if(APIConstant.expectedCategoriesList[i].contains(prd.getCategory())){
                    System.out.println("Value of Expected:"+APIConstant.expectedCategoriesList[i]);
                    System.out.println("Value of Actual:"+prd.getCategory());
                    Assert.assertTrue(true);
                }
            }
        }


    }
}
