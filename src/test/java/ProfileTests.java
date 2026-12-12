import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.ProfilePage;

public class ProfileTests extends BaseTest{
    @Test
    public void testChangeTheme() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        ProfilePage profilePage = new ProfilePage(getDriver());

        // Login to Koel Page:
        loginPage.login();
        //click on user profile:
        homePage.clickUserProfile();
        // click on oak theme
        profilePage.clickOakTheme();
        //Assertion:
        Assert.assertTrue(profilePage.isOakThemeSelected());
    }

    @Test
    public void changeProfileName() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        ProfilePage profilePage = new ProfilePage(getDriver());

        // Login to Koel Page:
        loginPage.login();
        //click on user profile:
        homePage.clickUserProfile();
        //generate random name for profile
        String randomName = profilePage.generateRandomName();
        System.out.println("Random name is: "+randomName);
        //Current Password
        profilePage.provideCurrentPassword("DEMO_PASSWORD");
        //provide new Generated name
        profilePage.provideProfileName(randomName);
        //click on Save button
        profilePage.clickOnSaveBtn();
        profilePage.waitForProfileName(randomName);
        //Assertions (Actual vs Expected)
        Assert.assertEquals(profilePage.actualProfileName.getText(), randomName);

    }
}
