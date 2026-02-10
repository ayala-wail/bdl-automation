import PageObject.HomePage;
import PageObject.Menu;
import PageObject.InsuranceCalculatorPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class InsuranceCalculatorTest extends BaseTest {

    @Test
    void testYeshivaStudentInsuranceCalculation() {
        HomePage home = new HomePage(driver);

        // שלב 1: מעבר אל דף דמי ביטוח (הוספת המתנות מפורשות)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // המתנה שהכפתור מוצג וקליקבילי
        WebElement mainMenuBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(.)='" + Menu.Insurance_Contributions.getMenuItem() + "']")));
        mainMenuBtn.click();

        WebElement subMenuBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(.)='דמי ביטוח לאומי']")));
        subMenuBtn.click();

        // בדיקת כותרת
        WebElement mainTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#lbl_title")));
        Assertions.assertEquals("דמי ביטוח לאומי", mainTitle.getText().trim());
// שלב 2: כניסה למחשבון

        WebElement calcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[.//strong[contains(normalize-space(text()),'מחשבון לחישוב דמי הביטוח')]]")
        ));
        calcLink.click();

        // דף מחשבון – ממתינים לכותרת
        InsuranceCalculatorPage calcPage = new InsuranceCalculatorPage(driver);
        calcPage.waitForHeaderText("חישוב דמי ביטוח");

        // יצירת אובייקט להרצת JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;

// --- בחירת תלמיד ישיבה ---
        WebElement yeshivaStudent = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='תלמיד ישיבה']")));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", yeshivaStudent); // גלילה למרכז המסך במקום לקצה
        js.executeScript("arguments[0].click();", yeshivaStudent); // לחיצה דרך JS למניעת חסימה

// --- בחירת זכר ---
        WebElement genderMale = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='זכר']")));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", genderMale); // גלילה למרכז המסך
        js.executeScript("arguments[0].click();", genderMale); // לחיצה דרך JS

// --- הזנת תאריך והמשך ---
        String birthDate = LocalDate.now().minusYears(18).minusDays(1)
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        calcPage.enterBirthDate(birthDate);
        calcPage.clickNext();
        // שלב שני: בחרי "לא" בקצבת נכות והמשיכי
        calcPage.waitForNoDisabilityPension();
        calcPage.selectNoDisability();
        calcPage.clickNext();

        // סיום: בדקי תוצאה מול ערכים צפויים
        calcPage.waitForInsuranceFeeResult();

// שימוש ב-assertTrue כדי לבדוק הכלה (Contains)
        Assertions.assertTrue(calcPage.getInsuranceFeeText().contains("48"),
                "Expected insurance fee to contain 48, but got: " + calcPage.getInsuranceFeeText());

        Assertions.assertTrue(calcPage.getHealthFeeText().contains("123"),
                "Expected health fee to contain 123, but got: " + calcPage.getHealthFeeText());

        Assertions.assertTrue(calcPage.getTotalFeeText().contains("171"),
                "Expected total fee to contain 171, but got: " + calcPage.getTotalFeeText());
    }
}