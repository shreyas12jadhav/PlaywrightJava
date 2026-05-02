package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private Page page;

//    private final String UserNameTextbox = "";
//    private final String PasswordTextbox = "";
//    private final String Loginbutton = "";
    
    public LoginPage(Page page) {
        this.page = page;
    }

    public void navigate() {
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    
    
//    public void enterPasswordOnly(String password) {
//    	page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Password")).fill(password);
//        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Login")).click();
//    	page.getByText("Required").textContent();
//        assertThat(page.getByText("Required")).isVisible();
//    }

    public void enterValidUsernameAndPassword(String username, String password) {
        page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Username")).fill(username);
        page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Password")).fill(password);
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Login")).click();
        assertThat(page.getByText("manda user")).isVisible();
        assertThat(page.getByRole(AriaRole.BANNER)).containsText("manda user");
        //assertThat(page.getByRole(AriaRole.BANNER).getByRole(AriaRole.IMG, new Locator.GetByRoleOptions().setName("profile picture"))).isVisible();
        //assertThat(page.getByRole(AriaRole.BANNER)).matchesAriaSnapshot("- img \"profile picture\"\n- paragraph: Marc Souza\n- text: ");
                
    }





}