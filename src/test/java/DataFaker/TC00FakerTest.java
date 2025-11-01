package DataFaker;

import Utilities.DataUtility;
import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class TC00FakerTest
{
    private WebDriver driver;

    Faker faker = new Faker();
    String usernameFaker = faker.name().username();
    String passwordFaker = faker.phoneNumber().phoneNumber();

    @BeforeMethod
    public void setUpDriver() throws IOException
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to(DataUtility.getPropertyData("environment","Login_Url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }


    @Test
    public void validLoginTestCase()
    {
        System.out.println(usernameFaker);
        new Pages.P01LoginPage(driver).userNameField(usernameFaker);
        System.out.println(passwordFaker);
        new Pages.P01LoginPage(driver).passwordField(passwordFaker);
        new Pages.P01LoginPage(driver).signInButton();
        Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }


    @AfterMethod
    public void quit()
    {
        driver.quit();
    }
}
