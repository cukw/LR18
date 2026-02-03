package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import pages.BrowserWindowsPage;

import static org.testng.Assert.assertTrue;

@Epic("DemoQA")
@Feature("Alerts, Frame & Windows")
public class BrowserWindowsTest extends BaseTest {

    @Test
    @Story("Browser Windows")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test opening new tab")
    public void shouldOpenNewTab() {
        BrowserWindowsPage page = new BrowserWindowsPage(driver);
        page.open();

        String mainHandle = page.getMainWindowHandle();
        page.clickNewTab();

        page.switchToNewWindow(mainHandle);
        String heading = page.getSampleHeading();

        assertTrue(heading.contains("sample"), "Heading should contain 'sample'");
        System.out.println("New tab test passed: " + heading);

        driver.close();
        page.switchToWindow(mainHandle);
    }

    @Test
    @Story("Browser Windows")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test opening new window")
    public void shouldOpenNewWindow() {
        BrowserWindowsPage page = new BrowserWindowsPage(driver);
        page.open();

        String mainHandle = page.getMainWindowHandle();
        page.clickNewWindow();

        page.switchToNewWindow(mainHandle);
        String heading = page.getSampleHeading();

        assertTrue(heading.contains("sample"), "Heading should contain 'sample'");
        System.out.println("New window test passed: " + heading);

        driver.close();
        page.switchToWindow(mainHandle);
    }
}
