package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;

import java.io.File;

public class ConnectTest  extends BaseTest {
    // TC06 - Contact Us Form

    @Test
    public void verifyContactUsForm() {

        ContactUsPage contact = new ContactUsPage(driver);

        contact.openContactUs();

        Assert.assertTrue(
                contact.isGetInTouchDisplayed()
        );

        contact.fillContactForm(
                "Menna",
                "menna.test@gmail.com",
                "Testing",
                "This is an automation testing message"
        );

        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/menna.txt";

        File file = new File(filePath);

        Assert.assertTrue(
                file.exists(),
                "Upload file does not exist!"
        );

        contact.uploadFile(file.getAbsolutePath());

        contact.submitForm();

        Assert.assertTrue(
                contact.isSuccessMessageDisplayed()
        );

        contact.clickHome();
    }



}
