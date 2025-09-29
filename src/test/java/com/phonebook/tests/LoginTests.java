package com.phonebook.tests;

import com.phonebook.data.UserData;
import com.phonebook.models.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTests extends TestBase {

    @BeforeMethod
    public void ensurePrecondition(){
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }
    }

    @Test(priority=1)
    public void loginPositiveTest() {
        logger.info("Login with data -->"+UserData.EMAIL+ "******"+UserData.PASSWORD);
        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
        app.getUser().clickOnLoginButton();
        Assert.assertTrue(app.getUser().isSignOutPresent());
    }
    @Test(priority=2)
    public void loginNegativeWithoutEmailTest() {
        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setPassword(UserData.PASSWORD));
        app.getUser().clickOnLoginButton();
        Assert.assertTrue(app.getUser().isAlertDisplayed());
    }
}
    //L30 Befor refactoring cleaning Selenium
//    @Test
//    public void loginPositiveTest(){
//        //click on Login link
//        click(By.cssSelector("[href='/login']"));
//        //enter email(click, очищение, занесение нов инфы, клик)
//        type(By.name("email"), "pedro12@gmail.com");
//        //enter password
//        type(By.name("password"), "1213141!wW");
//        //click login button
//        click(By.name("login"));
//        //verify SignOut is displayed
//        Assert.assertTrue(isElementPresent(By.xpath("//button[.='Sign Out']")));
//    }

