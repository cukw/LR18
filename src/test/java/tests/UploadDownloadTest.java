package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import pages.UploadDownloadPage;

import static org.testng.Assert.assertTrue;

@Epic("DemoQA")
@Feature("Elements")
public class UploadDownloadTest extends BaseTest {

    @Test
    @Story("Upload and Download")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test downloading a file")
    public void shouldDownloadFile() {
        UploadDownloadPage page = new UploadDownloadPage(driver);
        page.open();
        page.clickDownload();
        System.out.println("Download clicked successfully");
    }

    @Test
    @Story("Upload and Download")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test uploading a file")
    public void shouldUploadFile() {
        UploadDownloadPage page = new UploadDownloadPage(driver);
        page.open();
        page.uploadFile("testfile.txt");

        String uploadedPath = page.getUploadedPath();
        assertTrue(uploadedPath.contains("testfile.txt"), "File should be uploaded");
        System.out.println("Upload successful: " + uploadedPath);
    }
}
