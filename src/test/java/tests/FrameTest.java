package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends BaseTest {

    @Test
    public void frameSwitchTest() {

        FramePage frame =
                new FramePage(driver);

        driver.get("https://demoqa.com/frames");

        frame.switchToFrame("frame1");

        String text = driver.findElement(
                        By.id("sampleHeading"))
                .getText();

        Assert.assertTrue(
                text.contains("sample"));

        frame.switchMainPage();
    }
}