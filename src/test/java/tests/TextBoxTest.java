package tests;

import org.testng.annotations.Test;
import pages.TextBoxPage;

public class TextBoxTest extends BaseTest {

    @Test
    public void shouldFillTextBoxForm() {
        TextBoxPage page = new TextBoxPage(driver);
        page.open();
        page.setFullName("John Doe");
        page.setEmail("john@example.com");
        page.setCurrentAddress("Current address");
        page.setPermanentAddress("Permanent address");
        page.submit();
        String output = page.getOutput();
        System.out.println("Output: " + output);
    }
}
