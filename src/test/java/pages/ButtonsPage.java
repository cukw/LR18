package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ButtonsPage extends BasePage {
    private WebDriver driver;

    private By elementsCard = By.xpath("//h5[text()='Elements']/ancestor::div[@class='card mt-4 top-card']");
    private By buttonsMenuItem = By.xpath("//span[text()='Buttons']");
    private By doubleClickButton = By.id("doubleClickBtn");
    private By rightClickButton = By.id("rightClickBtn");
    private By clickMeButton = By.xpath("//button[text()='Click Me']");
    private By doubleClickMessage = By.xpath("//*[@id='doubleClickMessage']");
    private By rightClickMessage = By.xpath("//*[@id='rightClickMessage']");
    private By dynamicClickMessage = By.xpath("//*[@id='dynamicClickMessage']");

    public ButtonsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(elementsCard)
        );
        card.click();

        WebElement menuItem = wait.until(
                ExpectedConditions.elementToBeClickable(buttonsMenuItem)
        );
        menuItem.click();
    }

    public void doubleClick() {
        Actions actions = new Actions(driver);
        actions.doubleClick(
                wait.until(ExpectedConditions.elementToBeClickable(doubleClickButton))
        ).perform();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void rightClick() {
        Actions actions = new Actions(driver);
        actions.contextClick(
                wait.until(ExpectedConditions.elementToBeClickable(rightClickButton))
        ).perform();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickMe() {
        wait.until(ExpectedConditions.elementToBeClickable(clickMeButton)).click();
    }

    public String getDoubleClickMessage() {
        wait.until(ExpectedConditions.presenceOfElementLocated(doubleClickMessage));
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(doubleClickMessage)
        ).getText();
    }

    public String getRightClickMessage() {
        wait.until(ExpectedConditions.presenceOfElementLocated(rightClickMessage));
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(rightClickMessage)
        ).getText();
    }

    public String getDynamicClickMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dynamicClickMessage)
        ).getText();
    }
}
