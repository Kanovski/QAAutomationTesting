package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class HomePage extends BasePage {

    // Universal CSS selectors
    private final By iskilloLogo = By.cssSelector("#nav-link-home");
    private final By loginButton = By.cssSelector("#nav-link-login");
    private final By postCard = By.cssSelector(".post-feed-img");
    private final By postAuthorName = By.cssSelector(".post-user");
    private final By postImage = By.cssSelector(".post-feed-img img");
    private final By likeButton = By.cssSelector(".fa-heart");
    private final By postDateText = By.cssSelector(".post-date");
    private final By searchField = By.cssSelector("input#search-form");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Open home page and wait for the logo.
     */
    public void navigateToHome() {
        navigateTo("/posts/all");
        waitAndVisible(iskilloLogo);
    }

    /**
     * Click logo using BasePage click method.
     */
    public void clickLogo() {
        click(iskilloLogo);
    }

    /**
     * Click login and wait for URL to update.
     */
    public void clickLoginButton() {
        click(loginButton);
        waitForUrlToContain("login");
    }

    /**
     * Check visibility of header buttons.
     */
    public boolean isHomeButtonDisplayed() { return isElementVisible(iskilloLogo); }
    public boolean isLoginButtonDisplayed() { return isElementVisible(loginButton); }

    /**
     * Verify post elements are visible.
     */
    public boolean isPostInfoComplete() {
        waitAndVisible(postCard);
        return isElementVisible(postAuthorName) && isElementVisible(postImage);
    }

    /**
     * Methods for guest-restricted features.
     */
    public boolean isLikeButtonPresent() { return isElementVisible(likeButton); }
    public boolean isSearchVisible() { return isElementVisible(searchField); }

    public void clickOnAuthorName() {
        waitAndVisible(postCard);
        click(postAuthorName);
    }

    /**
     * Data extraction and navigation.
     */
    public String getPostDate() { return waitAndVisible(postDateText).getText(); }

    public boolean hasMinimumThreePosts() {
        waitAndVisible(postCard);
        return getElementsCount(postCard) >= 3;
    }

    public boolean areAllImagesVisible() {
        List<WebElement> images = getElements(postImage);
        for (WebElement img : images) {
            if (!img.isDisplayed()) return false;
        }
        return true;
    }

    public void goToCreatePostDirectly() { navigateTo("/posts/create"); }
    public void goToInvalidPostUrl() { navigateTo("/posts/wrong-link-999"); }

    /**
     * Get the HTML page title from the browser.
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Check if a post from a specific author is visible in the feed.
     * @param authorName the name to search for (e.g. "Agripina")
     */
    /**
     * Check if a post from Agripina is visible.
     * Recommendation: We use a safe CSS check and Scroll if needed.
     */
    /**
     * Final attempt to find Agripina's post using scrolling and smart text matching.
     */
    public boolean isAuthorPostVisible(String authorName) {
        // 1. Wait for the feed to be ready
        waitAndVisible(postCard);

        // 2. Get all author elements using universal CSS
        List<WebElement> authors = getElements(postAuthorName);

        for (WebElement author : authors) {
            // SCROLL logic: Move the screen to the element so Selenium can see it
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block: 'center'});", author);

            // TRIM and CLEAN the text from the element
            String actualName = author.getText().trim();

            // Console log for you to see what is happening
            System.out.println("DEBUG: Selenium is looking at author: [" + actualName + "]");

            // Use .contains() to avoid issues with hidden spaces or icons
            if (actualName.toLowerCase().contains(authorName.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

}
