package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TextBoxPage extends BasePage {
    private WebDriver driver;

    private By elementsCard = By.xpath("//h5[text()='Elements']/ancestor::div[@class='card mt-4 top-card']");
    private By textBoxMenuItem = By.xpath("//span[text()='Text Box']");
    private By fullNameInput = By.id("userName");
    private By emailInput = By.id("userEmail");
    private By currentAddressInput = By.id("currentAddress");
    private By permanentAddressInput = By.id("permanentAddress");
    private By submitButton = By.id("submit");
    private By output = By.id("output");

    public TextBoxPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(elementsCard)
        );
        card.click();

        WebElement menuItem = wait.until(
                ExpectedConditions.elementToBeClickable(textBoxMenuItem)
        );
        menuItem.click();
    }

    public void setFullName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameInput)).sendKeys(name);
    }

    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    public void setCurrentAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(currentAddressInput)).sendKeys(address);
    }

    public void setPermanentAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(permanentAddressInput)).sendKeys(address);
    }

    public void submit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public String getOutput() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(output)
        ).getText();
    }
}
