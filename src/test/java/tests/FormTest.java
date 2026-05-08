package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @Test
    public void practiceFormTest() {

        FormPage form =
                new FormPage(driver);

        form.openPracticeForm();

        form.fillForm(
                "Rohith",
                "M",
                "rohith@gmail.com",
                "9876543210");

        form.submitForm();
    }
}