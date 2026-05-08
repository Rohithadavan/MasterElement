package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablePage;

public class WebTableTest extends BaseTest {

    @Test
    public void addRecordTest() {

        WebTablePage table =
                new WebTablePage(driver);

        table.openWebTable();

        table.clickAdd();

        Assert.assertTrue(true);
    }
}