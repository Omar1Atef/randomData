package TestCases;

import Pages.P01LoginPage;
import Utilities.DataUtility;
import Utilities.Utility;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

public class TC01LoginTest
{
    private WebDriver driver;

//    Pages.P01LoginPage p;  //use anonymous object

    @BeforeMethod
    public void setUpDriver() throws IOException
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to(DataUtility.getPropertyData("environment","Login_Url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

/********************* using normal object ***********************/

//    @Test
//    public void validLoginTestCase()
//    {
//        p= new Pages.P01LoginPage(driver);
//        p.userNameField("admin");
//        p.passwordField("admin");
//        p.signInButton();
//        Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
//    }

/*************************using anonymous Object*******************/

//    @Test
//    public void validLoginTestCase()
//    {
//        new Pages.P01LoginPage(driver).userNameField("admin");
//        new Pages.P01LoginPage(driver).passwordField("admin");
//        new Pages.P01LoginPage(driver).signInButton();
//        Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
//    }


    /************************* using Fluent Pattern ********************/

    @Description("To Login the Website")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Omar")
    @Link(name = "Document", url = "https://www.selenium.dev/")
    @Issue("https://www.jira.com")
    @TmsLink("https://www.zephyrscale.com")
    @Epic("web")
    @Feature("login")
    @Story("valid login")

    @Test
    public void validLoginTestCase() throws IOException
    {
//        new P01LoginPage(driver).userNameField(DataUtility.getJsonData("validLoginData","username")) //username in json file
        userName();
        new P01LoginPage(driver).passwordField(DataUtility.getJsonData("validLoginData","password")) // password in json file
                .signInButton();
        Utility.screenShot(driver,"ValidLoginScreenshot");
        Assert.assertEquals(driver.getCurrentUrl(),DataUtility.getPropertyData("environment","Home_Url"));
    }

    @Step
    private void userName() throws FileNotFoundException
    {
        new P01LoginPage(driver).userNameField(DataUtility.getJsonData("validLoginData","username"));
    }

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }
}
