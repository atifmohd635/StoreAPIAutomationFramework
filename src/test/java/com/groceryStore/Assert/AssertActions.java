package com.groceryStore.Assert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class AssertActions {
    public void verifyResponseBodyAsString(String actual, String expected, String description){
        assertEquals(actual, expected, description);

    }
    public void verifyResponseBodyAsString(int actual, int expected, String description){
        assertEquals(actual, expected, description);

    }
    public void verifyStringKeyIsNotNull(String value, String description){
        assertNotNull(value);
    }
}
