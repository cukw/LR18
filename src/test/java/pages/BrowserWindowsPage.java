package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class BrowserWindowsPage extends BasePage {
    private WebDriver driver;

    private By alertsFrameWindowsCard = By.xpath("//h5[text()='Alerts, Frame & Windows']/ancestor::div[@class='card mt-4 top-card']");
    private By browserWindowsMenuItem = By.xpath("//span[text()='Browser Windows']");
    private By newTabButton = By.id("tabButton");
    private By newWindowButton = By.id("windowButton");
    private By sampleHeading = By.id("sampleHeading");

    public BrowserWindowsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(alertsFrameWindowsCard)
        );
        card.click();

        WebElement menuItem = wait.until(
                ExpectedConditions.elementToBeClickable(browserWindowsMenuItem)
        );
        menuItem.click();
    }

    public String getMainWindowHandle() {
        return driver.getWindowHandle();
    }

    public void clickNewTab() {
        wait.until(ExpectedConditions.elementToBeClickable(newTabButton)).click();
        try {
            Thread.sleep(2000);  // Даём браузеру время открыть новую вкладку
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickNewWindow() {
        wait.until(ExpectedConditions.elementToBeClickable(newWindowButton)).click();
        try {
            Thread.sleep(2000);  // Даём браузеру время открыть новое окно
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void switchToNewWindow(String mainHandle) {
        Set<String> handles = driver.getWindowHandles();
        for (String h : handles) {
            if (!h.equals(mainHandle)) {
                driver.switchTo().window(h);
                return;
            }
        }
    }

    public String getSampleHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sampleHeading)
        ).getText();
    }

    public void switchToWindow(String handle) {
        driver.switchTo().window(handle);
    }

    public void closeCurrentWindow() {
        driver.close();
    }
}
