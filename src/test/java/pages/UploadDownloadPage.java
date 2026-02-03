package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Paths;

public class UploadDownloadPage extends BasePage {
    private WebDriver driver;

    private By elementsCard = By.xpath("//h5[text()='Elements']/ancestor::div[@class='card mt-4 top-card']");
    private By uploadDownloadMenuItem = By.xpath("//span[text()='Upload and Download']");
    private By downloadButton = By.id("downloadButton");
    private By uploadInput = By.id("uploadFile");
    private By uploadedFilePath = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(elementsCard)
        );
        card.click();

        WebElement menuItem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(uploadDownloadMenuItem)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", menuItem);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        try {
            menuItem.click();
        } catch (Exception e) {
            System.out.println("Regular click failed, using JS click");
            js.executeScript("arguments[0].click();", menuItem);
        }

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickDownload() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(downloadButton));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", button);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        button.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void uploadFile(String fileName) {
        String resourcePath = Paths.get("src", "test", "resources", fileName).toAbsolutePath().toString();

        File file = new File(resourcePath);
        if (!file.exists()) {
            throw new RuntimeException("File not found: " + resourcePath + ". Please create this file.");
        }

        System.out.println("Uploading file: " + resourcePath);

        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(uploadInput));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", input);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        input.sendKeys(resourcePath);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getUploadedPath() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(uploadedFilePath)
        ).getText();
    }

    public boolean isFileUploaded(String fileName) {
        String uploadedPath = getUploadedPath();
        return uploadedPath.contains(fileName);
    }
}
