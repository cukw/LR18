package tests;

import org.testng.annotations.Test;
import pages.ButtonsPage;

public class ButtonsTest extends BaseTest {

    @Test
    public void shouldDoubleClick() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.doubleClick();
        String msg = page.getDoubleClickMessage();
        System.out.println("Double click: " + msg);
    }

    @Test
    public void shouldRightClick() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.rightClick();
        String msg = page.getRightClickMessage();
        System.out.println("Right click: " + msg);
    }

    @Test
    public void shouldClickMe() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.clickMe();
        String msg = page.getDynamicClickMessage();
        System.out.println("Click me: " + msg);
    }
}
