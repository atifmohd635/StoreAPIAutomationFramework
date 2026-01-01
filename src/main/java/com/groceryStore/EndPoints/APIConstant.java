package com.groceryStore.EndPoints;

public class APIConstant {
    public static String BaseURL="https://simple-grocery-store-api.click";
    public static String status="/status";
    public static String products="/products";

    public static String expectedStatusResponse="UP";
    public static String expectedCategoriesList[]={"fresh-produce", "meat-seafood", "bread-bakery", "coffee", "dairy", "candy"};
    public static int incorrectProductID=1111;

    public static String createACart="/carts/";
    public static String createdCartID;
}
