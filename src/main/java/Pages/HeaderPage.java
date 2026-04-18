package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * This page represents the top navigation bar.
 * It's like the steering wheel of a car - it helps you go to different places
 * no matter where you are currently sitting.
 */
public class HeaderPage extends BasePage {

    // Locators for the buttons that are always on top of the screen
    private final By homePageHeaderLink = By.cssSelector("#nav-link-home");
    private final By profilePageHeaderLink = By.cssSelector("#nav-link-profile");
    private final By newPostHeaderLink = By.cssSelector("#nav-link-new-post");

    /**
     * Standard setup for the Header.
     * @param driver the "hand" that controls the browser.
     */
    public HeaderPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks on the Profile button to see your own photos and information.
     */
    public void clickOnHeaderNavProfile() {
        click(profilePageHeaderLink);
    }

    /**
     * Clicks on the New Post button because you want to upload a new picture.
     */
    public void clickOnHeaderNavNewPost() {
        click(newPostHeaderLink);
    }

    /**
     * Clicks on the Home button to go back to the main wall with all posts.
     */
    public void clickOnHeaderNavHome() {
        click(homePageHeaderLink);
    }
}

