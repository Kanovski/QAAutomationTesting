package Tests;

import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void setUpHomePage() {
        homePage = new HomePage(driver);
        homePage.navigateToHome();
    }

    @Test(priority = 1, description = "Check if the logo takes us back to the home page.")
    public void test1_LogoRedirect() {
        homePage.clickLogo();
        Assert.assertTrue(homePage.getActualCurrentUrl().contains("posts/all"), "Logo failed!");
    }

    @Test(priority = 2, description = "Check if the Home button is visible on the screen.")
    public void test2_HomeButtonVisible() {
        Assert.assertTrue(homePage.isHomeButtonDisplayed(), "Home button is missing!");
    }

    @Test(priority = 3, description = "Check if the Login button is visible on the screen.")
    public void test3_LoginButtonVisible() {
        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Login button is missing!");
    }

    @Test(priority = 4, description = "Click Login and see if the login page opens.")
    public void test4_LoginNavigation() {
        homePage.clickLoginButton();
        Assert.assertTrue(homePage.getActualCurrentUrl().contains("login"), "Did not go to login page!");
    }

    @Test(priority = 5, description = "Check if posts show the author's name and a picture.")
    public void test5_PostInfoComplete() {
        Assert.assertTrue(homePage.isPostInfoComplete(), "Some post parts are missing!");
    }

    @Test(priority = 6, description = "Check if we can see the heart icon (like button) without login.")
    public void test6_LikeButtonPresent() {
        // Expected failure for guest users
        Assert.assertTrue(homePage.isLikeButtonPresent(), "Heart icon not found!");
    }

    @Test(priority = 7, description = "Check if the post date says it was made some time 'ago'.")
    public void test7_PostDateFormat() {
        Assert.assertTrue(homePage.getPostDate().contains("ago"), "Date format is wrong!");
    }

    @Test(priority = 8, description = "Try to open a broken link and see if the site keeps us safe.")
    public void test8_InvalidUrlHandling() {
        homePage.goToInvalidPostUrl();
        Assert.assertTrue(homePage.isHomeButtonDisplayed(), "System did not stay on a safe page!");
    }

    @Test(priority = 9, description = "Check if at least 3 posts load on the screen.")
    public void test9_MinimumPostsLoaded() {
        Assert.assertTrue(homePage.hasMinimumThreePosts(), "Found less than 3 posts!");
    }

    @Test(priority = 10, description = "Check if all pictures in the feed are visible to the eyes.")
    public void test10_ImagesVisible() {
        Assert.assertTrue(homePage.areAllImagesVisible(), "Some images are broken!");
    }

    @Test(priority = 11, description = "Try to find the search box without scrolling down.")
    public void test11_VerifySearchWithoutScrolling() {
        // Expected failure for guest users
        Assert.assertTrue(homePage.isSearchVisible(), "Search box is not visible!");
    }

    @Test(priority = 12, description = "Check if the site stops a guest from creating a post.")
    public void test12_RedirectToLogin() {
        homePage.goToCreatePostDirectly();
        Assert.assertTrue(homePage.getActualCurrentUrl().contains("login"), "No redirect to login!");
    }

    @Test(priority = 13, description = "Check if the name of the tab in the browser is 'ISkillo'.")
    public void test13_PageTitleAvailable() {
        Assert.assertEquals(homePage.getPageTitle(), "ISkillo", "The title is different!");
    }


}


