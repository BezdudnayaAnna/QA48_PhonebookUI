package com.phonebook.tests;

import com.phonebook.models.Contact;
import com.phonebook.models.User;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddContactTests extends TestBase {

    @BeforeMethod
    public void precondition() {
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }

        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail("pedro12@gmail.com").setPassword("1213141!wW"));
        app.getUser().clickOnLoginButton();
    }
    @Test
    public void addContactPositiveTest() {
        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(new Contact().
                setName("Alex").
                setLastName("Tolstoy").
                setPhone("1234567890").
                setEmail("Alex123@gmail.com").
                setAddress("Alex Tolstoy st4").
                setDescription("QA"));
        app.getContact().clickOnSaveButton();
        Assert.assertTrue(app.getContact().isContactAdded("Alex"));

    }

    @AfterMethod
    public void postCondition() {
        app.getContact().deleteContact();
    }
}
    //L30 Befor refactoring cleaning Selenium
    //pre-condition login
//    @BeforeMethod
//    public void precondition(){
//        clickOnLoginLink();
//        type(By.name("email"), "pedro12@gmail.com");
//        type(By.name("password"), "1213141!wW");
//        click(By.name("login"));
//    }
//    @Test
//    public void addContactPositiveTest(){
//        //click on link Add
//        click(By.cssSelector("[href='/add']"));
//        //enter name
//        type(By.cssSelector("input:nth-child(1)"),"Alex");
//        //enter last name
//        type(By.cssSelector("input:nth-child(2)"),"Tolstoy");
//        //enter phone
//        type(By.cssSelector("input:nth-child(3)"),"1234567890");
//        //enter email
//        type(By.cssSelector("input:nth-child(4)"),"Alex123@gmail.com");
//        //enter address
//        type(By.cssSelector("input:nth-child(5)"),"Alex Tolstoy st4");
//        //enter description
//        type(By.cssSelector("input:nth-child(6)"),"QA");
//        //click Save button
//        click(By.cssSelector(".add_form__2rsm2 button"));
//        //verify contact is added
//        Assert.assertTrue(isContactAdded("Alex"));
//
//    }
//    public boolean isContactAdded(String text) {
//        List<WebElement> contacts = driver.findElements(By.cssSelector("h2"));
//        for (WebElement element:contacts){
//            if(element.getText().contains(text))
//                return true;
//        }
//        return false;
//    }
//
//    @AfterMethod
//    //remove contact after adding
//    public void postCondition(){
//        //находим карточку созданную, click the contact we want to remove
//        //driver.findElement(By.cssSelector(".contact-item_card__2SOIM")).click();
//        click(By.cssSelector(".contact-item_card__2SOIM"));
//        //нажимаем Remove and click
//        //driver.findElement(By.xpath("//button[.='Remove']")).click();
//        click(By.xpath("//button[.='Remove']"));
//    }

