package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;


public class LaunchApplication extends BaseTest {

    @Test
    public void verifyApplicationTitle() {

        String title = driver.getTitle();

        System.out.println(title);

        Assert.assertTrue(
                title.contains("Orange"));
    }
}