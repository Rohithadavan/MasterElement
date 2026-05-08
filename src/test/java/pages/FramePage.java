package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {

    WebDriver driver;

    public FramePage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    public void switchToFrame(String id) {

        driver.switchTo().frame(id);
    }

    public void switchMainPage() {

        driver.switchTo().defaultContent();
    }
}