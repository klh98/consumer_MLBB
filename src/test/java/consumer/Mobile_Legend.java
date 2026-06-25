package consumer;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class Mobile_Legend {

    private static AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("appium:automationName", "UIAutomator2");
        options.setCapability("appium:platformName", "Android");
        options.setCapability("appium:ignoreHiddenApiPolicyError", true);

        options.setUdid("falrijtck78xrkhe");
        options.setAppPackage("com.jits.mbanking.abank.consumer.uat3");
        options.setAppActivity("com.jits.mbanking.abank.consumer.MainActivity");

        options.setNoReset(true);
        options.setFullReset(false);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= SIMPLE WAIT =================
    private void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 2)
    public void MLBB()
    {
        WebElement billPayment = driver.findElement(AppiumBy.accessibilityId("Bills & Payments"));
        billPayment.click();

        //Wait & Tap Internet
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Mobile Legends : Bang Bang\"]")))
                .click();
        waitFor(3);

        WebElement title = driver.findElement(
                AppiumBy.xpath("//*[@text='Mobile Legends : Bang Bang']")
        );

        String actualText = title.getText();
        String expectedText = "Mobile Legends : Bang Bang";

        Assert.assertEquals(actualText, expectedText);

        System.out.println("Text validation passed");

        //Tap on User ID field
        String UserID = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[1]";
        WebElement customer_id = driver.findElement(AppiumBy.xpath(UserID));
        customer_id.click();
        customer_id.sendKeys("testing");
        waitFor(3);

        //Zone ID
        WebElement zoneID = driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[2]"));
        zoneID.click();
        zoneID.sendKeys("testing");
        waitFor(5);

        //select product
       WebElement product =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"5 Diamonds (5 + 0 Bonus)\"))"
                )
        );
       product.click();

        //click next
        WebElement nextBtn =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Next\"))"
                )
        );
        nextBtn.click();
        waitFor(4);

        WebElement closeBtn = driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[2]")
        );
        closeBtn.click();
        waitFor(3);

        WebElement cancelBtn = driver.findElement(
                AppiumBy.xpath("//*[@text='Cancel']")
        );
        cancelBtn.click();
        waitFor(3);

        WebElement crossBtn = driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[2]")
        );
        crossBtn.click();
        waitFor(3);
    }


    @Test(priority = 1)
    public void Mobile()
    {
        WebElement billPayment = driver.findElement(AppiumBy.accessibilityId("Bills & Payments"));
        billPayment.click();

        //Wait & Tap Internet
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Mobile Legends : Bang Bang\"]")))
                .click();
        waitFor(2);

        WebElement title = driver.findElement(
                AppiumBy.xpath("//*[@text='Mobile Legends : Bang Bang']")
        );

        String actualText = title.getText();
        String expectedText = "Mobile Legends : Bang Bang";

        Assert.assertEquals(actualText, expectedText);
        System.out.println("Text validation passed");

        //Tap on User ID field
//        String UserID = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[1]";
//        WebElement customer_id = driver.findElement(AppiumBy.xpath(UserID));
//        customer_id.click();
//        customer_id.sendKeys("");
//        waitFor(3);

        //Zone ID
//        WebElement zoneID = driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[2]"));
//        zoneID.click();
//        zoneID.sendKeys("");
//        waitFor(5);

        //select product
        WebElement product =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"5 Diamonds (5 + 0 Bonus)\"))"
                )
        );
        product.click();

        //click next
        WebElement nextBtn =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Next\"))"
                )
        );
        nextBtn.click();
        waitFor(5);

//        WebElement back = driver.findElement(
//                AppiumBy.xpath("//*[@text='No, thanks']")
//        );
//        back.click();

        WebElement closeBtn = driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[2]")
        );
        closeBtn.click();

        WebElement cancelBtn = driver.findElement(
                AppiumBy.xpath("//*[@text='Cancel']")
        );
        cancelBtn.click();


        WebElement crossBtn = driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[2]")
        );
        crossBtn.click();

    }


    @Test(priority = 3)
    public void MobileLegend()
    {
        WebElement billPayment = driver.findElement(AppiumBy.accessibilityId("Bills & Payments"));
        billPayment.click();

        //Wait & Tap MobileLegend
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Mobile Legends : Bang Bang\"]")))
                .click();
        waitFor(2);

        WebElement title = driver.findElement(
                AppiumBy.xpath("//*[@text='Mobile Legends : Bang Bang']")
        );

        String actualText = title.getText();
        String expectedText = "Mobile Legends : Bang Bang";

        Assert.assertEquals(actualText, expectedText);
        System.out.println("Text validation passed");

        //Tap on User ID field
        String UserID = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[1]";
        WebElement customer_id = driver.findElement(AppiumBy.xpath(UserID));
        customer_id.click();
        customer_id.sendKeys("39353234");
        waitFor(3);

        //Zone ID
        WebElement zoneID = driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[2]"));
        zoneID.click();
        zoneID.sendKeys("2059");
        waitFor(5);

        //select product
        WebElement product =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"5 Diamonds (5 + 0 Bonus)\"))"
                )
        );
        product.click();

        //click next
        WebElement nextBtn =  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Next\"))"
                )
        );
        nextBtn.click();
        waitFor(7);

        //click select
        WebElement selectBtn =  driver.findElement(AppiumBy.accessibilityId("Select"));
        selectBtn.click();
        waitFor(5);

        //click buyNow
        WebElement buyBtn =  driver.findElement(
                AppiumBy.xpath("//*[@text='Buy Now']"));
        buyBtn.click();
        waitFor(5);

        WebElement password_one = driver.findElement(AppiumBy.accessibilityId("1"));
        password_one.click();
        WebElement password_two = driver.findElement(AppiumBy.accessibilityId("1"));
        password_two.click();
        WebElement password_three = driver.findElement(AppiumBy.accessibilityId("2"));
        password_three.click();
        WebElement password_four = driver.findElement(AppiumBy.accessibilityId("2"));
        password_four.click();
        WebElement password_five = driver.findElement(AppiumBy.accessibilityId("3"));
        password_five.click();
        WebElement password_six = driver.findElement(AppiumBy.accessibilityId("3"));
        password_six.click();
        waitFor(10);

        //click closeBtn
        WebElement close = driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[2]")
        );
        close.click();
        waitFor(5);

    }

}