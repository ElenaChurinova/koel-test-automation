import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class PlaylistsTests extends BaseTest{

    @Test
    public void testCreatePlaylist() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        String newPlaylistName = "OOO5";
        String expectedSuccessMsg = "Created playlist \"" + newPlaylistName + ".\"";

        // Login to Koel
        loginPage.login();
        // click create a new playlist btn
        homePage.clickNewPlaylistBtn();
        //click New playlist option
        homePage.chosePlaylistOption();
        //create a playlist name
        homePage.enterNewPlaylistName(newPlaylistName);
        //Assert
        Assert.assertEquals(homePage.waitForSuccessMsgText(),expectedSuccessMsg);
    }
    @Test
    public void testDeletePlaylist()  {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        String name ="test25";
        String expectedDeletedMessage = "Deleted playlist \"" + name + ".\"";
        // Login to Koel
        loginPage.login();
        //click new Playlist Btn
       homePage.clickNewPlaylistBtn();
       //choose playlist option
        homePage.chosePlaylistOption();
       // enter new playlist name
        homePage.enterNewPlaylistName(name);
        //delete playlist
        homePage.clickDeleteBtn();
        //Assert
        Assert.assertEquals(homePage.waitForSuccessMsgText(),expectedDeletedMessage);
    }
    @Test
    public void testRenamePlaylist() {
        LoginPage loginPage = new LoginPage(getDriver());
        HomePage homePage = new HomePage(getDriver());
        String newPlaylistName ="kpo";
        String updatedPlaylistMsg = "Updated playlist \"" + newPlaylistName + ".\"";

        // Login to Koel
        loginPage.login();
        //chose playlist
        homePage.doubleClickPlaylist();
        //clear and rename playlist
        homePage.enterNewPlaylistName(newPlaylistName);
        //Assert (Actual vs Expected)
        Assert.assertEquals(homePage.waitForSuccessMsgText(),updatedPlaylistMsg);

    }

}
