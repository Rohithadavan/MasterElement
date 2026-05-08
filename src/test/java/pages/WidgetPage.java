package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WidgetPage extends BasePage {

    WebDriver driver;

    By widgetsMenu =
            By.xpath("//h5[text()='Widgets']");

    By datePicker =
            By.xpath("//span[text()='Date Picker']");

    By dateInput =
            By.id("datePickerMonthYearInput");

    public WidgetPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    public void openDatePicker() {

        click(widgetsMenu);

        click(datePicker);
    }

    public void selectDate(String date) {

        WebElement element =
                driver.findElement(dateInput);

        element.clear();

        element.sendKeys(date);

        element.sendKeys(Keys.ENTER);
    }

    public String getDate() {

        return driver.findElement(dateInput)
                .getAttribute("value");
    }
}