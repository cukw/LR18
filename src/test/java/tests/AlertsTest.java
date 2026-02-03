package tests;

import org.testng.annotations.Test;
import pages.AlertsPage;

public class AlertsTest extends BaseTest {

    @Test
    public void shouldAcceptAlert() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickAlertButton();
        String text = page.getAlertText();
        System.out.println("Alert: " + text);
        page.acceptAlert();
    }

    @Test
    public void shouldAcceptConfirmDialog() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickConfirmButton();
        String text = page.getAlertText();
        System.out.println("Confirm: " + text);
        page.acceptAlert();
    }

    @Test
    public void shouldFillAndAcceptPrompt() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickPromptButton();
        page.fillPromptAndAccept("Test");
    }
}
