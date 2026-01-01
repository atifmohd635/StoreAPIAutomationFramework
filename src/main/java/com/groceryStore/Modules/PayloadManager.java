package com.groceryStore.Modules;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.groceryStore.Pojos.Response.*;

import java.lang.reflect.Type;
import java.util.List;


public class PayloadManager {
    Gson gson;
    public Status getResponseOfStatus(String getResponseOfStatus){
        gson= new Gson();
        Status status=gson.fromJson(getResponseOfStatus, Status.class);
        return status;
    }

    public List<AllProducts> getResponseOfverifyAllProductsPresent(String getResponseOfverifyAllProductsPresent){
        gson= new Gson();
        Type productListType = new TypeToken<List<AllProducts>>() {}.getType();
        List<AllProducts> products =
                gson.fromJson(getResponseOfverifyAllProductsPresent, productListType);
        return products;
    }
    public GetOneProductPOJO getResponseOfGetOneProduct(String getResponseOfGetOneProduct){
        gson= new Gson();
        GetOneProductPOJO getOneProduct=gson.fromJson(getResponseOfGetOneProduct, GetOneProductPOJO.class);
        return getOneProduct;
    }

    public RespPOJOCreateACart getResponseOfTestToCreateCart(String getResponseOfTestToCreateCart){
        gson= new Gson();
        RespPOJOCreateACart respPOJOCreateACart =gson.fromJson(getResponseOfTestToCreateCart, RespPOJOCreateACart.class);
        return respPOJOCreateACart;
    }
    public RespPOJOForGettingCreatedCart getResponseOfTesToGetTheCreatedCart(String getResponseOfTesToGetTheCreatedCart){
        gson= new Gson();
        RespPOJOForGettingCreatedCart respPOJOForGettingCreatedCart =gson.fromJson(getResponseOfTesToGetTheCreatedCart, RespPOJOForGettingCreatedCart.class);
        return respPOJOForGettingCreatedCart;
    }
}
