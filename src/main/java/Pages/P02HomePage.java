package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P02HomePage
{

    private WebDriver driver;

    public P02HomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    private final By logOutButtonLocator = By.xpath("/html/body/header/nav/button");


    public P01LoginPage logoutButton()
    {
        driver.findElement(logOutButtonLocator).click();
        return new P01LoginPage(driver);
    }

}
