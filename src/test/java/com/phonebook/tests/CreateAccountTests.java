package com.phonebook.tests;

import com.phonebook.data.UserData;
import com.phonebook.models.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CreateAccountTests extends TestBase {

    SoftAssert softAssert= new SoftAssert();

    @BeforeMethod
    public void ensurePrecondition(){
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }
    }
    @Test(enabled = false)
    public void newUserRegistrationPositiveTest() {
        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
        app.getUser().clickOnRegistrationByButton();
        Assert.assertTrue(app.getUser().isSignOutPresent());

    }
    @Test
    public void existedUserRegistrationNegativeTest() {
        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
        app.getUser().clickOnRegistrationByButton();
        softAssert.assertTrue(app.getUser().isAlertDisplayed());
        softAssert.assertTrue(app.getUser().isErrorMessegePresent());
        softAssert.assertAll();
        //Befor soft assert (03.09) Assert.assertTrue((isAlertDisplayed()));
    }
}
    //L30 Befor Cleaning Selenium
//    @Test
//    public void newUserRegistrationPositiveTest() {
//        // автоматический имэйл int i= (int)((System.currentTimeMillis()/1000)%3600);
//        //click on Login link
//        click(By.cssSelector("[href='/login']"));
//        //enter email(click, очищение, занесение нов инфы, клик)
//        // автоматический имэйл type(By.name("email"), "pedro12"+i+"@gmail.com");
//        type(By.name("email"), "pedro12@gmail.com");
//        //enter password
//        type(By.name("password"), "1213141!wW");
//        //click registration button
//        click(By.name("registration"));
//        //verify SignOut is displayed
//        Assert.assertTrue(isElementPresent(By.xpath("//button[.='Sign Out']")));
//
//    }
//
//    @Test
//    public void existedUserRegistrationNegativeTest() {
//        //click on Login link
//        click(By.cssSelector("[href='/login']"));
//        //enter email(click, очищение, занесение нов инфы, клик)
//        type(By.name("email"), "pedro12@gmail.com");
//        //enter password
//        type(By.name("password"), "1213141!wW");
//        //click registration button
//        click(By.name("registration"));
//        //assert убираем
//        //verify alert is displayed
//        Assert.assertTrue((isAlertDisplayed()));
//    }


    //L29Positive tests before refactoring
//    @Test
//    public void newUserRegistrationPositiveTest() {
//        //click on Login link
//        driver.findElement(By.cssSelector("[href='/login']")).click();
//        //enter email(click, очищение, занесение нов инфы, клик)
//        driver.findElement(By.name("email")).click();
//        driver.findElement(By.name("email")).clear();
//        driver.findElement(By.name("email")).sendKeys("pedro12@gmail.com");
//        //enter password
//        driver.findElement(By.name("password")).click();
//        driver.findElement(By.name("password")).clear();
//        driver.findElement(By.name("password")).sendKeys("1213141!wW");
//        //click registration button
//        driver.findElement(By.name("registration")).click();
//        //verify SignOut is displayed
//        Assert.assertTrue(isElementPresent(By.xpath("//button[.='Sign Out']")));
//
//    }

