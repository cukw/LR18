package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {
    private WebDriver driver;

    private By alertsFrameWindowsCard = By.xpath("//h5[text()='Alerts, Frame & Windows']/ancestor::div[@class='card mt-4 top-card']");
    private By alertsMenuItem = By.xpath("//span[text()='Alerts']");

    private By alertButton = By.id("alertButton");
    private By timerAlertButton = By.id("timerAlertButton");
    private By confirmButton = By.id("confirmButton");
    private By promptButton = By.id("promtButton");

    public AlertsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(alertsFrameWindowsCard)
        );
        card.click();

        WebElement menuItem = wait.until(
                ExpectedConditions.elementToBeClickable(alertsMenuItem)
        );
        menuItem.click();
    }

    public void clickAlertButton() {
        wait.until(ExpectedConditions.elementToBeClickable(alertButton)).click();
    }

    public void clickTimerAlertButton() {
        wait.until(ExpectedConditions.elementToBeClickable(timerAlertButton)).click();
    }

    public void clickConfirmButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public void clickPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(promptButton)).click();
    }

    public String getAlertText() {
        org.openqa.selenium.Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        return alert.getText();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    public void fillPromptAndAccept(String text) {
        org.openqa.selenium.Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );
        alert.sendKeys(text);
        alert.accept();
    }
}
