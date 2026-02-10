import PageObject.HomePage;
import PageObject.Menu;
import PageObject.UnemploymentCalculatorPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UnemploymentCalculatorTest extends BaseTest {

    @Test
    void testUnemploymentCalculation() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // שלב 1: ניווט
        WebElement mainBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space(.)='" + Menu.Allowances_and_Benefits.getMenuItem() + "']")));
        mainBtn.click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space(.)='אבטלה']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'למחשבוני דמי אבטלה')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'חישוב דמי אבטלה')]"))).click();

        UnemploymentCalculatorPage page = new UnemploymentCalculatorPage(driver);

        // שלב 2: פרטים אישיים
        page.fillEndWorkDate(LocalDate.now().minusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        page.fillAge();

        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id, 'NextButton') or @value='המשך']")));
        js.executeScript("arguments[0].click();", nextBtn);

        // שלב 3: משכורות
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[contains(@id, 'Txt_Sallary')]")));
        page.fillSalaries();

        // לחיצה על כדור חישוב
        WebElement calcBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@id, 'NextButton') or @value='המשך' or contains(@id, 'Calculate')]")));
        js.executeScript("arguments[0].click();", calcBtn);

        // שלב 4: גלילה ואימות תוצאות
        // גלילה חזקה לסוף העמוד כדי לחשוף את התוצאות
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        // המתנה עד שהטקסט של התוצאות מופיע בדף
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'דמי אבטלה ליום')]")));

        // בדיקות סופיות
        Assertions.assertTrue(page.isResultsDisplayed(), "דף תוצאות לא מוצג!");
        Assertions.assertTrue(page.hasAverageDailySalary(), "לא נמצא 'שכר יומי ממוצע'");
        Assertions.assertTrue(page.hasDailyUnemploymentBenefit(), "לא נמצא 'דמי אבטלה ליום'");
        Assertions.assertTrue(page.hasMonthlyUnemploymentBenefit(), "לא נמצא 'דמי אבטלה לחודש'");
    }
}