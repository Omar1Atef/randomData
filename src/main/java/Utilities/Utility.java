package Utilities;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

public class Utility
{
    /**
     * Write Description What This Function Do (Utility function to click on any element with wait)
     * @param driver
     * @param locator
     */

    //TODO: Clicking On Elements

    public static void clickOnElements(WebDriver driver, By locator)
    {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }

    /**
     *
     * @param driver
     * @param locator
     * @param text
     */


    //TODO: Send Data

    public static void sendData(WebDriver driver, By locator, String text)
    {
        new WebDriverWait(driver,Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(text);
    }

    private static final String Screenshot_Directory_Path= "screenshots/";

    public static void screenShot(WebDriver driver,String screenshotName) throws IOException
    {
        File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File target = new File(Screenshot_Directory_Path + screenshotName + ".png");
        FileUtils.copyFile(src,target);

        Allure.addAttachment(screenshotName, new FileInputStream(target.getPath())); //to add it allure report
    }
    //@Attachment()

}
