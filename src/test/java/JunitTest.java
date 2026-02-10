import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class JunitTest extends BaseTest{

//    WebElement login= driver.findElement(By.id("user-name"));
//    WebElement password= driver.findElement(By.id("password"));
//
//@Test
//    public void SixProd()
//{
//
//    driver.get("https://www.saucedemo.com/");
//    login.sendKeys("standard_user");
//    password.sendKeys("secret_sauce");
//    driver.findElement(By.id("login-button")).click();
//    List<WebElement> products=driver.findElements(By.className("inventory_item"));
//    Assertions.assertEquals("6",products.size(),"יש 6 פריטים בעמוד");
//}
//
//@Test
//    public void TowInCart()
//{
//    driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
//    driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
//    String amountProducts= driver.findElement(By.className("shopping_cart_badge")).getText();
//    Integer x=Integer.valueOf(amountProducts);
//    Assertions.assertEquals("2",x,"יש 2 פריטים בעגלה");
//}
//@Test
//    public void logError()
//{
//    driver.quit();
//    driver = new ChromeDriver();
//    driver.get("https://www.saucedemo.com/");
//    login= driver.findElement(By.id("user-name"));
//    login.sendKeys("locked_out_user");
//    password= driver.findElement(By.id("password"));
//    password.sendKeys("secret_sauce");
//    driver.findElement(By.id("login-button")).click();
//    String s=driver.findElement(By.cssSelector(".error h3")).getText();
//    Assertions.assertEquals("Epic sadface: Sorry, this user has been locked out.",s,"בדיקת הודעה ליוזר נעול");
//}
}
