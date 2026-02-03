package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Attachments;

import java.io.File;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final String BASE_URL = "https://demoqa.com";
    private static final int MAX_RETRIES = 3;
    private static final int PAGE_LOAD_TIMEOUT = 90;
    private static final int SCRIPT_TIMEOUT = 30;
    private static final int IMPLICIT_WAIT = 5;
    private static final int WAIT_TIMEOUT = 20;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-extensions");

        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-default-apps");
        options.addArguments("--disable-sync");
        options.addArguments("--disable-component-extensions-with-background-pages");

        String tempDir = System.getProperty("java.io.tmpdir");
        File chromeDataDir = new File(tempDir, "chrome_data_" + System.nanoTime());
        String chromeDataPath = chromeDataDir.getAbsolutePath();

        System.out.println("Chrome data dir: " + chromeDataPath);
        options.addArguments("--user-data-dir=" + chromeDataPath);

        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        try {
            driver = new ChromeDriver(options);
        } catch (Exception e) {
            System.err.println("Failed to create ChromeDriver: " + e.getMessage());
            throw new SkipException("Cannot create ChromeDriver: " + e.getMessage());
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(SCRIPT_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));

        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));

        try {
            loadBasePageWithRetry(MAX_RETRIES);
        } catch (Exception e) {
            System.err.println("Failed to load base page: " + e.getMessage());
            try {
                driver.quit();
            } catch (Exception ex) {
                System.err.println("Error quitting driver: " + ex.getMessage());
            }
            throw new SkipException("Cannot load DemoQA: " + e.getMessage());
        }
    }

    private void loadBasePageWithRetry(int retries) throws Exception {
        Exception lastException = null;

        for (int i = 0; i < retries; i++) {
            try {
                System.out.println("Loading DemoQA... attempt " + (i + 1) + "/" + retries);
                driver.get(BASE_URL);
                System.out.println("Successfully loaded DemoQA");
                return;
            } catch (org.openqa.selenium.TimeoutException e) {
                System.err.println("Timeout on attempt " + (i + 1));
                lastException = e;

                if (i < retries - 1) {
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        if (lastException != null) {
            throw lastException;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try {
                if (!result.isSuccess() && result.getStatus() != ITestResult.SKIP) {
                    try {
                        Attachments.attachScreenshot(driver, "Failure");
                    } catch (Exception e) {
                        System.err.println("Screenshot failed: " + e.getMessage());
                    }
                }
            } finally {
                try {
                    // Закрываем все окна перед quit
                    for (String handle : driver.getWindowHandles()) {
                        driver.switchTo().window(handle);
                        driver.close();
                    }
                } catch (Exception e) {
                    System.err.println("Error closing windows: " + e.getMessage());
                }

                try {
                    driver.quit();
                    System.out.println("Browser closed");
                } catch (Exception e) {
                    System.err.println("Quit error: " + e.getMessage());
                }
            }
        }
    }
}
