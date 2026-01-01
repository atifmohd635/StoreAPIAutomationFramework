package com.groceryStore.Test.GetOneProduct;

import com.groceryStore.Assert.AssertActions;
import com.groceryStore.Base.BaseTest;
import com.groceryStore.EndPoints.APIConstant;
import com.groceryStore.Modules.PayloadManager;
import com.groceryStore.Pojos.Response.AllProducts;
import com.groceryStore.Pojos.Response.GetOneProductPOJO;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Random;

public class GetOneProduct extends BaseTest {

    @Test
    @Owner("Atif")
    @Description("Verify that user is able to get One Product from ")
    public void GetOneProductByID(){
        requestSpecification.basePath(APIConstant.products);
        response= RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(200);
        List<AllProducts> allProducts=payloadManager.getResponseOfverifyAllProductsPresent(response.asString());
        int size=allProducts.size();
        Random random = new Random();
        int number = random.nextInt(size) + 1;
        String getOneProductURL=APIConstant.products+"/"+allProducts.get(number).getId();
        System.out.println("Size is>>"+getOneProductURL);

        requestSpecification.basePath(getOneProductURL);
        response=RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(200);

        GetOneProductPOJO getOneProductPOJO=payloadManager.getResponseOfGetOneProduct(response.asString());
        int IdReceived=getOneProductPOJO.getId();
        System.out.println("ID received from resp:"+IdReceived);
        assertActions.verifyResponseBodyAsString(IdReceived, allProducts.get(number).getId(), "Verify that correct ID is received");
    }

    @Test
    @Owner("Atif")
    @Description("Verify that user is able to get One Product from ")
    public void GetOneProductwithIncorrectID() {
        String basePathForIncorrectIdProduct=APIConstant.products+"/"+APIConstant.incorrectProductID;
        requestSpecification.basePath(basePathForIncorrectIdProduct);
        response=RestAssured.given(requestSpecification).when().get();
        validatableResponse=response.then();
        validatableResponse.statusCode(404);

    }

}
