package com.phonebook.tests;

import com.phonebook.fw.ApplicationManager;
import org.openqa.selenium.remote.Browser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;
import java.util.Arrays;

public class TestBase {

    Logger logger= LoggerFactory.getLogger(TestBase.class);

    protected static ApplicationManager app = new
            ApplicationManager(System.getProperty("browser", Browser.CHROME.browserName()));


    //@BeforeMethod
    @BeforeSuite
    public void setUp(){
        app.init();
    }


    //@AfterMethod(enabled = true)
    @AfterSuite
    public void tearDown(){
        app.stop();
    }

    @BeforeMethod
    public  void startTest(Method method, Object[]p){
        logger.info("Start test"+ method.getName() + Arrays.asList(p));
    }

    @AfterMethod
    public void stopTest(ITestResult result){
        if(result.isSuccess()){
            logger.info("PASSED: "+result.getMethod().getMethodName());
        }else {
            logger.error("FAILED: " + result.getMethod().getMethodName() +
                    "/ Screenshot path: " + app.getUser().takeScreenShot());
        }
        logger.info("Stop test");
        logger.info("*****************************************************************");

    }
}
//!!!!!!!!!!!!!!!!!!!!!!!!L34
//package com.phonebook.tests;
//
//import com.phonebook.fw.ApplicationManager;
//import org.openqa.selenium.remote.Browser;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.testng.ITestResult;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.BeforeSuite;
//
//import java.lang.reflect.Method;
//
//public class TestBase {
//
//    Logger logger= LoggerFactory.getLogger(TestBase.class);
//
//    protected static ApplicationManager app = new
//            ApplicationManager(System.getProperty("browser", Browser.CHROME.browserName()));
//
//
//    //@BeforeMethod
//    @BeforeSuite
//    public void setUp(){
//        app.init();
//    }
//
//
//    //@AfterMethod(enabled = true)
//    @AfterSuite
//    public void tearDown(){
//        app.stop();
//    }
//
//    @BeforeMethod
//    public  void startTest(Method method){
//        logger.info("Start test"+ method.getName());
//    }
//
//    @AfterMethod
//    public void stopTest(ITestResult result){
//        if(result.isSuccess()){
//            logger.info("PASSED: "+result.getMethod().getMethodName());
//        }else {
//            logger.error("FAILED: " + result.getMethod().getMethodName() +
//                    "/ Screenshot path: " + app.getUser().takeScreenShot());
//        }
//        logger.info("Stop test");
//        logger.info("*****************************************************************");
//
//    }
//}



//!!!!!!!!!!!!!!!!!!!!!!!!L32
//public class TestBase {
//
//    protected ApplicationManager app = new ApplicationManager();
//
//    @BeforeMethod
//    public void setUp(){
//        app.init();
//    }
//
//    @AfterMethod(enabled = true)
//    public void tearDown(){
//        app.stop();
//    }
//
//}

//!!!!!!!!!!!!!!!!!!!!!!!!L31 Befor Value Object Value
//public class TestBase {
//    WebDriver driver;
//
//    @BeforeMethod
//    public void setUp(){
//        driver= new ChromeDriver();
//        driver.get("https://telranedu.web.app");
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }
//
//    @AfterMethod(enabled = true)
//    public void tearDown(){
//        driver.quit();
//    }
//
//    //for number of elements; refactoring 4.пред.метод не универс,тк ищет т один элемент.Пишем для любого кол-ва
//    public boolean isElementPresent (By locator) {
//        return driver.findElements(locator).size()>0;
//    }
//
//    public boolean isHomeComponentPresent(){
//        return isElementPresent(By.cssSelector("div:nth-child(2)>div>div>h1"));
//    }
//
//    public void type(By locator, String text) {
//        if(text!=null) {
//            click(locator);
//            driver.findElement(locator).clear();
//            driver.findElement(locator).sendKeys(text);
//        }
//
//    }
//    public void click(By locator) {
//        driver.findElement(locator).click();
//    }
//    public boolean isAlertDisplayed() {
//
//        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(20)).
//                until(ExpectedConditions.alertIsPresent());
//        if (alert == null) {
//            return false;
//        } else {
//            driver.switchTo().alert();// переключает действие на алерт
//            alert.accept(); // и кликает на кнопку ОК
//            return true;
//        }
//    }
//    public void clickOnRegistrationByButton() {
//        click(By.name("registration"));
//    }
//
//    //to understand how we modify method type for email=null
////    @Test
////    public void loginNegativeWithoutEmailTest() {
////        clickOnLoginLink();
////        fillRegisterLoginForm(new User().setPassword("1213141!wW"));
////        clickOnLoginButton();
////        Assert.assertTrue(isAlertDisplayed());
////    }
//
//    public void fillRegisterLoginForm(User user) {
//        type(By.name("email"), user.getEmail());
//        type(By.name("password"), user.getPassword());
//    }
//    public void clickOnLoginLink() {
//        click(By.cssSelector("[href='/login']"));
//    }
//    public boolean isSignOutPresent() {
//        return isElementPresent(By.xpath("//button[.='Sign Out']"));
//    }
//    public void clickOnLoginButton() {
//        click(By.name("login"));
//    }
//
//    public void clickOnSaveButton() {
//        click(By.cssSelector(".add_form__2rsm2 button"));
//    }
//
//    public void fillContactForm(Contact contact) {
//        type(By.cssSelector("input:nth-child(1)"), contact.getName());
//        type(By.cssSelector("input:nth-child(2)"), contact.getLastName());
//        type(By.cssSelector("input:nth-child(3)"), contact.getPhone());
//        type(By.cssSelector("input:nth-child(4)"), contact.getEmail());
//        type(By.cssSelector("input:nth-child(5)"), contact.getAddress());
//        type(By.cssSelector("input:nth-child(6)"), contact.getDescription());
//    }
//
//    public void clickOnAddLink() {
//        click(By.cssSelector("[href='/add']"));
//    }
//
//    public boolean isContactAdded(String text) {
//        List<WebElement> contacts = driver.findElements(By.cssSelector("h2"));
//        for (WebElement element:contacts){
//            if(element.getText().contains(text))
//                return true;
//        }
//        return false;
//    }
//
//    public void deleteContact() {
//        click(By.cssSelector(".contact-item_card__2SOIM"));
//        click(By.xpath("//button[.='Remove']"));
//    }
//
//    protected int sizeOfContacts() {
//        if (isElementPresent(By.cssSelector(".contact-item_card__2SOIM"))) {
//            return driver.findElements(By.cssSelector(".contact-item_card__2SOIM")).size();
//        }
//        return 0;
//    }
//
//    public void pause(int millis) {
//        try {
//            Thread.sleep(millis);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    //03.09 из create account negative
//    protected boolean isErrorMessegePresent() {
//        return isElementPresent(By.cssSelector(".login_login__3EHKB>div"));
//
//    }
//}


//!!!!!!!!!!!!!!!!!!!!!!!!L30, Before cleaning Selenium
//WebDriver driver;
//
//@BeforeMethod
//public void setUp(){
//    driver= new ChromeDriver();
//    driver.get("https://telranedu.web.app");
//    driver.manage().window().maximize();
//    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//}
//
//@AfterMethod(enabled = true)
//public void tearDown(){
//    driver.quit();
//}
//
////for number of elements; refactoring 4.пред.метод не универс,тк ищет т один элемент.Пишем для любого кол-ва
//public boolean isElementPresent (By locator) {
//    return driver.findElements(locator).size()>0;
//}
//
//public boolean isHomeComponentPresent(){
//    return isElementPresent(By.cssSelector("div:nth-child(2)>div>div>h1"));
//}
//
//public void type(By locator, String text) {
//    click(locator);
//    driver.findElement(locator).clear();
//    driver.findElement(locator).sendKeys(text);
//}
//public void click(By locator) {
//    driver.findElement(locator).click();
//}
//public boolean isAlertDisplayed() {
//
//    Alert alert = new WebDriverWait(driver, Duration.ofSeconds(20)).
//            until(ExpectedConditions.alertIsPresent());
//    if (alert == null) {
//        return false;
//    } else {
//        return true;
//    }
//}
//public void clickOnRegistrationByButton() {
//    click(By.name("registration"));
//}
//public void fillRegisterLoginForm(String email, String password) {
//    type(By.name("email"), email);
//    type(By.name("password"), password);
//}
//public void clickOnLoginLink() {
//    click(By.cssSelector("[href='/login']"));
//}
//public boolean isSignOutPresent() {
//    return isElementPresent(By.xpath("//button[.='Sign Out']"));
//}
//public void clickOnLoginButton() {
//    click(By.name("login"));
//}
//
//public void clickOnSaveButton() {
//    click(By.cssSelector(".add_form__2rsm2 button"));
//}
//
//public void fillContactForm(String name, String lastName, String phone, String email, String address, String description) {
//    type(By.cssSelector("input:nth-child(1)"), name);
//    type(By.cssSelector("input:nth-child(2)"), lastName);
//    type(By.cssSelector("input:nth-child(3)"), phone);
//    type(By.cssSelector("input:nth-child(4)"), email);
//    type(By.cssSelector("input:nth-child(5)"), address);
//    type(By.cssSelector("input:nth-child(6)"), description);
//}
//
//public void clickOnAddLink() {
//    click(By.cssSelector("[href='/add']"));
//}
//
//public boolean isContactAdded(String text) {
//    List<WebElement> contacts = driver.findElements(By.cssSelector("h2"));
//    for (WebElement element:contacts){
//        if(element.getText().contains(text))
//            return true;
//    }
//    return false;
//}
//
//public void deleteContact() {
//    click(By.cssSelector(".contact-item_card__2SOIM"));
//    click(By.xpath("//button[.='Remove']"));
//}
//
//protected int sizeOfContacts() {
//    if (isElementPresent(By.cssSelector(".contact-item_card__2SOIM"))) {
//        return driver.findElements(By.cssSelector(".contact-item_card__2SOIM")).size();
//    }
//    return 0;
//}
//
//public void pause(int millis) {
//    try {
//        Thread.sleep(millis);
//    } catch (InterruptedException e) {
//        throw new RuntimeException(e);
//    }
//}