package test;

import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {
       LoginPage loginPage = new LoginPage(page);
 
        test.info("Navigating to login page");
        loginPage.navigate() ;
        loginPage.enterValidUsernameAndPassword("Admin", "admin123");
        
    }

}