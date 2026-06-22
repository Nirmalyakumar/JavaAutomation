package com.Framework.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPages {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPages(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(xpath = "//button[@id='eva_closeBtn']")
    WebElement eva;

    @FindBy(xpath = "//span[normalize-space()='Customer Login']")
    WebElement lgnbtn;

    @FindBy(id = "txtEmail")
    WebElement email;

    @FindBy(xpath = "//input[@id='shwotp']")
    WebElement continuebtn;

    // UPDATE THIS LOCATOR AFTER INSPECTING PASSWORD FIELD
    @FindBy(xpath = "//input[@type='password']")
    WebElement password;

    @FindBy(xpath = "//input[@ng-click=\"Authenticate('P')\"]")
    WebElement loginbtn;

    public void login_SauceLabs(String uname, String pass) throws Exception {

        wait.until(ExpectedConditions.elementToBeClickable(eva)).click();

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Login or Signup']")));

        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();

        wait.until(ExpectedConditions.elementToBeClickable(lgnbtn)).click();
        System.out.println("login btn clicked");

        wait.until(ExpectedConditions.visibilityOf(email));
        email.clear();
        email.sendKeys(uname);
        System.out.println("Email entered");

        wait.until(ExpectedConditions.elementToBeClickable(continuebtn)).click();
        System.out.println("Continue clicked");

        wait.until(ExpectedConditions.visibilityOf(password));
        password.sendKeys(pass);
        System.out.println("Password entered");

        wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
        System.out.println("Login clicked");
    }
}