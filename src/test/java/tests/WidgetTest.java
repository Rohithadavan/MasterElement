package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends BaseTest {

    @Test
    public void datePickerTest() {

        WidgetPage widget =
                new WidgetPage(driver);

        widget.openDatePicker();

        widget.selectDate("05/08/2026");

        String date =
                widget.getDate();

        Assert.assertTrue(
                date.contains("05"));
    }
}