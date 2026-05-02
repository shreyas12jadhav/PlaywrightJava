package test;

import org.testng.annotations.Test;
import base.BaseTest;

public class FirstTest extends BaseTest {

    @Test
    public void verifyTitle() {

        page.navigate("https://google.com/ncr");

        if (page.isVisible("button:has-text('Accept all')")) {
            page.click("button:has-text('Accept all')");
        }

        System.out.println("Title: " + page.title());
    }
}