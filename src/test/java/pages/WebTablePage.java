package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablePage extends BasePage {

    By elements = By.xpath("//h5[text()='Elements']");
    By webTables = By.xpath("//span[text()='Web Tables']");
    By addButton = By.id("addNewRecordButton");

    public WebTablePage(WebDriver driver) {

        super(driver);
    }

    public void openWebTable() {

        click(elements);

        click(webTables);
    }

    public void clickAdd() {

        click(addButton);
    }
}