package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P01LoginPage
{

    private WebDriver driver;


    private final By userNameLocator = By.id("inputUsername");
    private final By passwordLocator = By.id("inputPassword");
    private final By signInButtonLocator = By.id("loginButton");

    public P01LoginPage(WebDriver driver)  //Constructor
    {
        this.driver = driver;
    }


    public P01LoginPage userNameField(String username)
    {
        Utility.sendData(driver,userNameLocator,username);
        return this;  //return new Pages.P01LoginPage(driver);
    }

    public P01LoginPage passwordField(String password)
    {
        Utility.sendData(driver,passwordLocator,password);
        return this; //return new Pages.P01LoginPage(driver);
    }

    public P02HomePage signInButton()
    {
        Utility.clickOnElements(driver,signInButtonLocator);
        return new P02HomePage(driver);
    }


//    public P01LoginPage userNameField(String username)
//    {
//        driver.findElement(userNameLocator).sendKeys(username);
//        return this;  //return new Pages.P01LoginPage(driver);
//    }
//
//    public P01LoginPage passwordField(String password)
//    {
//        driver.findElement(passwordLocator).sendKeys(password);
//        return this; //return new Pages.P01LoginPage(driver);
//    }
//
//    public P02HomePage signInButton()
//    {
//        driver.findElement(signInButtonLocator).click();
//        return new P02HomePage(driver);
//    }


//    public void userNameField(String username)
//    {
//        driver.findElement(userNameLocator).sendKeys(username);
//    }
//
//    public void passwordField(String password)
//    {
//        driver.findElement(passwordLocator).sendKeys(password);
//    }
//
//    public void signInButton()
//    {
//        driver.findElement(signInButtonLocator).click();
//    }

}
