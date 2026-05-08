package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    WebDriver driver;

    By alertWindow =
            By.xpath("//h5[text()='Alerts, Frame & Windows']");

    By alerts =
            By.xpath("//span[text()='Alerts']");

    By simpleAlert =
            By.id("alertButton");

    public AlertPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    public void openAlerts() {

        click(alertWindow);

        click(alerts);
    }

    public void clickSimpleAlert() {

        click(simpleAlert);
    }

    public void acceptAlert() {

        Alert alert = driver.switchTo().alert();

        alert.accept();
    }
}