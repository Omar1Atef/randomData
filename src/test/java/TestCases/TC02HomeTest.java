package TestCases;

import Pages.P01LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC02HomeTest
{
    private WebDriver driver;


    @BeforeMethod
    public void setUpDriver()
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void validLogoutTestCase()
    {
        new P01LoginPage(driver)
                .userNameField("admin")
                .passwordField("admin")
                .signInButton()
                //new P02HomePage(driver).logoutButton();
                .logoutButton();
        Assert.assertNotEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }
}

