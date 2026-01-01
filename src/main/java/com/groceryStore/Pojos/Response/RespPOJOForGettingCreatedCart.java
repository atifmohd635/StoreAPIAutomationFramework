package com.groceryStore.Pojos.Response;

import java.util.List;

public class RespPOJOForGettingCreatedCart {
    private List<RespPOJOOfItems> items;

    public List<RespPOJOOfItems> getItems() {
        return items;
    }

    public void setItems(List<RespPOJOOfItems> items) {
        this.items = items;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    private String created;
}
