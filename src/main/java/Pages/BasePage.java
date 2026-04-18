package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    protected final By inputFileElement = By.cssSelector("input.file[type ='file']");
    protected static final String baseUrl = "http://training.skillo-bg.com:4300";

    /**
     * Initialize the WebDriver
     * determined and explicit wait
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Default constructor for the page.
     */
    public BasePage() {
    }
    /**
     * Find all elements located by the given selector after waiting for visibility.
     */
    protected List<WebElement> getElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    /**
     * Takes a small piece of a URL and glues it to the main website address.
     * @param urlSuffix the small part of the URL (example: "/login")
     * @return the full complete URL address
     */
    protected String getExpectedUrl(String urlSuffix) {
        return baseUrl + urlSuffix;
    }

    /**
     * Returning of the current URL from the browser's address bar.
     */
    public String getActualCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Stands still and waits until a button or link is ready to be clicked.
     * @param locator where the element is hidden (the address)
     * @return the element once it is ready for clicking
     */
    protected WebElement waitAndClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits until an element is not just in the code, but actually visible on the screen.
     * @param locator the address of the element
     * @return the element when you can finally see it
     */
    protected WebElement waitAndVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Checks if the element exists in the HTML code, even if it is hidden from the eyes.
     * @param locator the address of the element
     * @return the element when it appears in the code
     */
    protected WebElement waitPresentInDom(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Navigates the browser to the base URL plus the given suffix.
     * @param urlSuffix the end of the address you want to visit
     */
    protected void navigateTo(String urlSuffix) {
        driver.get(baseUrl + urlSuffix);
    }

    /**
     * Waits for the element to be clickable, then clicks it.
     * @param locator the {@link By} locator of the element to click
     */
    protected void click(By locator) {
        waitAndClickable(locator).click();
    }

    /**
     * Waits for a box, wipes out any old text inside it, and types new text.
     * @param locator where the input box is
     * @param text what you want to type inside
     */
    protected void typeText(By locator, String text) {
        waitAndVisible(locator).clear();
        waitAndVisible(locator).sendKeys(text);
    }

    /**
     * Waits for a box and types text immediately without deleting what was there before.
     * @param locator the {@link By} locator of the input field
     * @param text the text to append
     */
    protected void typeTextWithoutClear(By locator, String text) {
        waitAndVisible(locator).sendKeys(text);
    }

    /**
     * Waits until the browser URL exactly matches the given URL.
     * @param url the full address we are waiting for
     */
    protected void waitForUrl(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }

    /**
     * Keeps checking the address bar until it sees a specific word or part in the URL.
     * @param urlPart the piece of text we want to find in the URL
     */
    protected void waitForUrlToContain(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Counts the number of elements matching the locator (waits for visibility first).
     * @param locator the {@link By} locator
     * @return the number of matching elements
     */
    protected int getElementsCount(By locator) {
        waitAndVisible(locator);
        return driver.findElements(locator).size();
    }

    /**
     * Tries to see if an element is on the screen. If it's not there, it doesn't crash, just says "false".
     * @param locator the address of the element
     * @return true if seen, false if invisible or missing
     */
    protected boolean isElementVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            System.out.println("Element" + locator + "NOT FOUND");
            return false;
        }
    }

    /**
     * Presses a button on your keyboard (like ENTER or ESC) globally on the page.
     * @param key the keyboard button you want to press
     */
    public void pressKeyboardKey(Keys key) {
        try {
            Actions action = new Actions(driver);
            action.sendKeys(key).build().perform();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Finds the hidden "Upload" spot and gives it the file path from your computer.
     * @param file the actual file object you want to upload
     */
    public void uploadPicture(File file) {
        waitPresentInDom(inputFileElement).sendKeys(file.getAbsolutePath());
    }
}
