package com.Framework.TestCase;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Framework.Pages.BaseClass;
import com.Framework.Pages.LoginPages;

public class LoginEaseMyTrip extends BaseClass
{
    @Test
    public void loginApp() throws Exception
    {
    	 
        LoginPages loginPage = PageFactory.initElements(driver, LoginPages.class);
        
        Thread.sleep(2000);

        String username = excel.getStringData("Login", 0, 0);
        String password = excel.getStringData("Login", 0, 1);
        Thread.sleep(5000);
        loginPage.login_SauceLabs(username, password);
        Thread.sleep(5000);
    }
}