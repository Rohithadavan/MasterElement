package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    By formsMenu = By.xpath("//h5[text()='Forms']");
    By practiceForm = By.xpath("//span[text()='Practice Form']");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By mobile = By.id("userNumber");
    By submit = By.id("submit");

    public FormPage(WebDriver driver) {

        super(driver);
    }

    public void openPracticeForm() {

        click(formsMenu);

        click(practiceForm);
    }

    public void fillForm(String fn,
                         String ln,
                         String mail,
                         String num) {

        type(firstName, fn);

        type(lastName, ln);

        type(email, mail);

        type(mobile, num);
    }

    public void submitForm() {

        click(submit);
    }
}