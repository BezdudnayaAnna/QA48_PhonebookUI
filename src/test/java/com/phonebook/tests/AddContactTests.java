package com.phonebook.tests;

import com.phonebook.data.ContactData;
import com.phonebook.data.UserData;
import com.phonebook.models.Contact;
import com.phonebook.models.User;
import com.phonebook.utils.DataProviders;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AddContactTests extends TestBase {

    @BeforeMethod
    public void precondition() {
        if(!app.getUser().isLoginLinkPresent()){
            app.getUser().clickOnSignOutButton();
        }

        app.getUser().clickOnLoginLink();
        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
        app.getUser().clickOnLoginButton();
    }

    @Test
    public void addContactPositiveTest() {
        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(new Contact().
                setName(ContactData.NAME).
                setLastName(ContactData.LASTNAME).
                setPhone(ContactData.PHONE).
                setEmail(ContactData.EMAIL).
                setAddress(ContactData.ADDRESS).
                setDescription(ContactData.DESCRIPTION));
        app.getContact().clickOnSaveButton();
        Assert.assertTrue(app.getContact().isContactAdded(ContactData.NAME));

    }

    @Test(dataProvider = "addNewContact", dataProviderClass = DataProviders.class)
    public void addContactPositiveFromDataProviderTest(String name,
                                                       String lastname,
                                                       String  phone,
                                                       String email,
                                                       String address,
                                                       String description) {

        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(new Contact().
                setName(name).
                setLastName(lastname).
                setPhone(phone).
                setEmail(email).
                setAddress(address).
                setDescription(description));
        app.getContact().clickOnSaveButton();
        Assert.assertTrue(app.getContact().isContactAdded(name));

    }

    @Test(dataProvider = "addNewContactWithCsv", dataProviderClass = DataProviders.class)
    public void addContactPositiveFromDataProviderWithCsvFileTest(Contact contact) {

        app.getContact().clickOnAddLink();
        app.getContact().fillContactForm(contact);
        app.getContact().clickOnSaveButton();
        Assert.assertTrue(app.getContact().isContactAdded(contact.getName()));
    }

    @AfterMethod
    public void postCondition() {
        app.getContact().deleteContact();
    }
}

//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!L34  before main/utils
//package com.phonebook.tests;
//
//import com.phonebook.data.ContactData;
//import com.phonebook.data.UserData;
//import com.phonebook.models.Contact;
//import com.phonebook.models.User;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import java.io.*;
//        import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.List;
//
//public class AddContactTests extends TestBase {
//
//    @BeforeMethod
//    public void precondition() {
//        if(!app.getUser().isLoginLinkPresent()){
//            app.getUser().clickOnSignOutButton();
//        }
//
//        app.getUser().clickOnLoginLink();
//        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
//        app.getUser().clickOnLoginButton();
//    }
//
//    @Test
//    public void addContactPositiveTest() {
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(new Contact().
//                setName(ContactData.NAME).
//                setLastName(ContactData.LASTNAME).
//                setPhone(ContactData.PHONE).
//                setEmail(ContactData.EMAIL).
//                setAddress(ContactData.ADDRESS).
//                setDescription(ContactData.DESCRIPTION));
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded(ContactData.NAME));
//
//    }
//
//    @DataProvider
//    public Iterator<Object[]> addNewContact(){
//        List<Object[]> list=new ArrayList<>();
//        list.add(new  Object[]{"Oliver", "Kan", "1234567890",
//                "kan@gm", "Rehovot", "QA"});
//        list.add(new  Object[]{"Oliver", "Kan", "1234567898",
//                "kan1@gm", "Rehovot", "QA"});
//        list.add(new  Object[]{"Oliver", "Kan", "12345678911",
//                "kan2@gm", "Rehovot", "QA"});
//        return list.iterator();
//    }
//    @Test(dataProvider = "addNewContact")
//    public void addContactPositiveFromDataProviderTest(String name,
//                                                       String lastname,
//                                                       String  phone,
//                                                       String email,
//                                                       String address,
//                                                       String description) {
//
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(new Contact().
//                setName(name).
//                setLastName(lastname).
//                setPhone(phone).
//                setEmail(email).
//                setAddress(address).
//                setDescription(description));
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded(name));
//
//    }
//
//    @DataProvider
//    public Iterator<Object[]>addNewContactWithCsv() throws IOException {
//        List<Object[]> list=new ArrayList<>();
//        BufferedReader reader=new BufferedReader((new FileReader
//                (new File("src/test/resources/Contact.csv"))));
//        String line = reader.readLine();
//
//        while (line!=null) {
//            String[] split = line.split(",");
//
//            list.add(new Object[]{new Contact().setName(split[0])
//                    .setLastName(split[1])
//                    .setPhone(split[2])
//                    .setEmail(split[3])
//                    .setAddress(split[4])
//                    .setDescription(split[5])});
//            line = reader.readLine();
//        }
//
//        return list.iterator();
//
//    }
//    @Test(dataProvider = "addNewContactWithCsv")
//    public void addContactPositiveFromDataProviderWithCsvFileTest(Contact contact) {
//
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(contact);
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded(contact.getName()));
//    }
//
//    @AfterMethod
//    public void postCondition() {
//        app.getContact().deleteContact();
//    }
//}
//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!L34 before(.csv files etc.)

//package com.phonebook.tests;
//
//import com.phonebook.data.ContactData;
//import com.phonebook.data.UserData;
//import com.phonebook.models.Contact;
//import com.phonebook.models.User;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.List;
//
//public class AddContactTests extends TestBase {
//
//    @BeforeMethod
//    public void precondition() {
//        if(!app.getUser().isLoginLinkPresent()){
//            app.getUser().clickOnSignOutButton();
//        }
//
//        app.getUser().clickOnLoginLink();
//        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
//        app.getUser().clickOnLoginButton();
//    }
//    @DataProvider
//    public Iterator<Object[]> addNewContact(){
//        List<Object[]> list=new ArrayList<>();
//        list.add(new  Object[]{"Oliver", "Kan", "1234567890",
//                "kan@gm", "Rehovot", "QA"});
//        list.add(new  Object[]{"Oliver", "Kan", "1234567898",
//                "kan1@gm", "Rehovot", "QA"});
//        list.add(new  Object[]{"Oliver", "Kan", "12345678911",
//                "kan2@gm", "Rehovot", "QA"});
//        return list.iterator();
//    }
//    @Test(dataProvider = "addNewContact")
//    public void addContactPositiveFromDataProviderTest(String name,
//                                                       String lastname,
//                                                       String  phone,
//                                                       String email,
//                                                       String address,
//                                                       String description) {
//
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(new Contact().
//                setName(name).
//                setLastName(lastname).
//                setPhone(phone).
//                setEmail(email).
//                setAddress(address).
//                setDescription(description));
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded(name));
//
//    }
//
//    @Test
//    public void addContactPositiveTest() {
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(new Contact().
//                setName(ContactData.NAME).
//                setLastName(ContactData.LASTNAME).
//                setPhone(ContactData.PHONE).
//                setEmail(ContactData.EMAIL).
//                setAddress(ContactData.ADDRESS).
//                setDescription(ContactData.DESCRIPTION));
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded(ContactData.NAME));
//
//    }
//
//    @AfterMethod
//    public void postCondition() {
//        app.getContact().deleteContact();
//    }
//}


//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!L33 Befor DataDriven Tests (
//public class AddContactTests extends TestBase {
//
//    @BeforeMethod
//    public void precondition() {
//        if(!app.getUser().isLoginLinkPresent()){
//            app.getUser().clickOnSignOutButton();
//        }
//
//        app.getUser().clickOnLoginLink();
//        app.getUser().fillRegisterLoginForm(new User().setEmail(UserData.EMAIL).setPassword(UserData.PASSWORD));
//        app.getUser().clickOnLoginButton();
//    }
//    @Test
//    public void addContactPositiveTest() {
//        app.getContact().clickOnAddLink();
//        app.getContact().fillContactForm(new Contact().
//                setName(ContactData.NAME).
//                setLastName(ContactData.LASTNAME).
//                setPhone(ContactData.PHONE).
//                setEmail(ContactData.EMAIL).
//                setAddress(ContactData.ADDRESS).
//                setDescription(ContactData.DESCRIPTION));
//        app.getContact().clickOnSaveButton();
//        Assert.assertTrue(app.getContact().isContactAdded("Alex"));
//
//    }
//
//    @AfterMethod
//    public void postCondition() {
//        app.getContact().deleteContact();
//    }
//}

    //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!L30 Befor refactoring cleaning Selenium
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

