package com.phonebook.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTests extends TestBase {

    @BeforeMethod
    public void ensurePrecondition(){
        if(!app.getHome().isHomeComponentPresent()){
            app.getHome().clickOnHomeLink();
        }
    }
    @Test
    public void isHomeComponentPresentTest() {

        Assert.assertTrue(app.getHome().isHomeComponentPresent());
    }

}

//public class HomePageTests extends TestBase{
//    WebDriver driver;
//    @BeforeMethod
//    public void setUp(){
//        driver= new ChromeDriver();
//        driver.get("https://telranedu.web.app");
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }
//    @AfterMethod
//    public void tearDown(){
//        driver.quit();
//    }
//    @Test
//    public void isHomeComponentPresentTest(){
//        //1. поиск элем на странице WebElement element1 = driver.findElement(By.cssSelector("div:nth-child(2)>div>div>h1"));
//        //System.out.println("HomeComponent "+isHomeComponentPresent());
//        //3. написали, как искать елем; получили тру\фолз; теперь заканчиваем теат написанием ассерта:нужно чтобы тест падал,есл не найден елем
//        Assert.assertTrue(isHomeComponentPresent());
//    }
//
//    //for one element 2. хотим не просто написать метод для поиска, а знать нашел или нет
//    public boolean isHomeComponentPresent(){
//        return driver.findElements(By.cssSelector("div:nth-child(2)>div>div>h1")).size()>0;
//    }
//    //for number of elements; refactoring 4.пред.метод не универс,тк ищет т один элемент.Пишем для любого кол-ва
//    public boolean isElementPresent (By locator) {
//        return driver.findElements(locator).size()>0;
//    }
//}