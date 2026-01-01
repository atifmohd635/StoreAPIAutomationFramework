package com.groceryStore.Test.Cart;

import org.testng.ITestContext;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddItemToCart {

    @Test
    public void TestToAddIteam(){

        ITestContext context = Reporter.getCurrentTestResult()
                .getTestContext();
        String cartId = (String) context.getSuite().getAttribute("CreatedCartIDGlobalVariable");
        System.out.println("Check>"+cartId);


    }
}
