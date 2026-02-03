package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.ByteArrayInputStream;

public final class Attachments {
    private Attachments() {
    }

    public static void attachScreenshot(WebDriver driver, String name) {
        try {
            // Проверка что сессия ещё активна
            if (driver instanceof RemoteWebDriver) {
                RemoteWebDriver rwd = (RemoteWebDriver) driver;
                if (rwd.getSessionId() == null) {
                    System.err.println("Session is null, skipping screenshot");
                    return;
                }
            }

            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), ".png");
        } catch (Exception e) {
            System.err.println("Error taking screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void attachText(String name, String content) {
        try {
            Allure.addAttachment(name, "text/plain", new ByteArrayInputStream(content.getBytes()), ".txt");
        } catch (Exception e) {
            System.err.println("Error attaching text: " + e.getMessage());
        }
    }

    public static void attachJson(String name, String jsonContent) {
        try {
            Allure.addAttachment(name, "application/json", new ByteArrayInputStream(jsonContent.getBytes()), ".json");
        } catch (Exception e) {
            System.err.println("Error attaching JSON: " + e.getMessage());
        }
    }
}
