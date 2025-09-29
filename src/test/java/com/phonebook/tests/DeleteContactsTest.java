package com.phonebook.tests;

import com.phonebook.data.ContactData;
import com.phonebook.data.UserData;
import com.phonebook.models.Contact;
import com.phonebook.models.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DeleteContactsTest extends TestBase {
    @BeforeMethod
    public void precondition() {
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }

        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
        app.getUser().clickOnLoginButton();

        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(new Contact().
                setName(ContactData.NAME).
                setLastName(ContactData.LASTNAME).
                setPhone(ContactData.PHONE).
                setEmail(ContactData.EMAIL).
                setAddress(ContactData.ADDRESS).
                setDescription(ContactData.DESCRIPTION));
        app.getContact().clickOnSaveButton();
    }

    @Test
    public void deleteContactTest() {
        int sizeBefore = app.getContact().sizeOfContacts();
        app.getContact().deleteContact();
        app.getContact().pause(1000);
        int sizeAfter = app.getContact().sizeOfContacts();
        Assert.assertEquals(sizeAfter, sizeBefore - 1);
    }

}
    //test:click on the card
//click on Remove button
//count contacts before and after


    //L30 Befor refactoring cleaning Selenium
//    public class DeleteContactsTest extends TestBase {
//        //precondition
//        //login
//        //add
//        @BeforeMethod
//        public void precondition() {
//            click(By.cssSelector("[href='/login']"));
//            type(By.name("email"), "pedro12@gmail.com");
//            type(By.name("password"), "1213141!wW");
//            click(By.name("login"));
//
//        }
//
//        @Test
//        public void addContactPositiveTest() {
//            click(By.cssSelector("[href='/add']"));
//            type(By.cssSelector("input:nth-child(1)"), "Alex");
//            type(By.cssSelector("input:nth-child(2)"), "Tolstoy");
//            type(By.cssSelector("input:nth-child(3)"), "1234567890");
//            type(By.cssSelector("input:nth-child(4)"), "Alex123@gmail.com");
//            type(By.cssSelector("input:nth-child(5)"), "Alex Tolstoy st4");
//            type(By.cssSelector("input:nth-child(6)"), "QA");
//            click(By.cssSelector(".add_form__2rsm2 button"));
//        }
//
//        @Test
////add contact and count befor and after
//        public void deleteContactTest() {
//            int sizeBefore = sizeOfContacts();
//            click(By.cssSelector(".contact-item_card__2SOIM"));
//            click(By.xpath("//button[.='Remove']"));
//            pause(1000);
//            int sizeAfter = sizeOfContacts();
//            //убеждаемся, что лист предыдущий=лист текущий-1, те что добавлен 1 контакт
//
//            Assert.assertEquals(sizeAfter, sizeBefore - 1);
//        }
//
//        //verify contact is deleted(by list size)
////count the number of contacts before adding
//        private int sizeOfContacts() {
//            if (isElementPresent(By.cssSelector(".contact-item_card__2SOIM"))) {
//                return driver.findElements(By.cssSelector(".contact-item_card__2SOIM")).size();
//            }
//            return 0;
//        }
//
//        //Assert отрабытывает быстрее метода формирования листов, чтобы ассерт выполнялся позже, делаем метод пауза
//        public void pause(int millis) {
//            try {
//                Thread.sleep(millis);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
////test:click on the card
////click on Remove button
////count contacts before and after

