package com.angelfidelino.restassured;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParametarizedTest {

    @Test(dataProvider = "userData")
    public void test(String name, String lastName) {
        System.out.println(name+" "+lastName);
    }
    @DataProvider(name = "userData")
    public Object[][] getData() {
        return new String[][] {{"Angel", "Lopez"}, {"Milca", "Rodriguez"}, {"Silvano", "Lopez"}};
    }
}
