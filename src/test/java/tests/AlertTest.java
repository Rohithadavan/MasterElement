package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void simpleAlertTest() {

        AlertPage alert =
                new AlertPage(driver);

        alert.openAlerts();

        alert.clickSimpleAlert();

        alert.acceptAlert();

        Assert.assertTrue(true);
    }
}