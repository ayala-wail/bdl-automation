import PageObject.Menu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class AllowancesBreadcrumbsTest extends BaseTest {

    @ParameterizedTest(name = "בדיקת נתיב עבור: {0}")
    @CsvSource({
            "אבטלה, אבטלה",
            "זקנה, אזרח ותיק",
            "ילדים, ילדים",
            "נכות כללית, נכות כללית",
            "נפגעי עבודה, נפגעי עבודה"
    })
    void testBreadcrumbs(String subMenuName, String expectedBreadcrumb) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. לחיצה על תפריט ראשי: קצבאות והטבות
        WebElement mainBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(.)='" + Menu.Allowances_and_Benefits.getMenuItem() + "']")));
        mainBtn.click();

        // 2. מציאת תת-התפריט הספציפי ולחיצה עליו
        // שימוש ב-XPath שמחפש קישור בתוך אזור התפריט כדי למנוע כפילויות
        By subMenuLocator = By.xpath("//a[contains(text(),'" + subMenuName + "')]");
        WebElement subMenuBtn = wait.until(ExpectedConditions.presenceOfElementLocated(subMenuLocator));

        // גלילה ולחיצה עם JS - הכי בטוח נגד אלמנטים שמוסתרים ע"י תפריטים צפים
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", subMenuBtn);
        js.executeScript("arguments[0].click();", subMenuBtn);

        // 3. אימות ה-Breadcrumbs (נתיב הניווט)
        // הסלקטור מעודכן למבנה הנפוץ ביותר באתר (ul.breadcrumb או div#breadcrumbs)
         List<WebElement> breadcrumbLocator = driver.findElements(By.cssSelector(".breadcrumbs-item"));

       String actualBreadcrumbText=breadcrumbLocator.stream().map(WebElement::getText).map(text->text.replace("\n","").trim()).filter(t->!t.isEmpty()).collect(Collectors.joining("/"));

        // הדפסת לוג לטרמינל למעקב
        System.out.println("דף נוכחי: " + subMenuName + " | טקסט שנמצא בנתיב: " + actualBreadcrumbText);

        // בדיקה שהערך המצופה מופיע בתוך הנתיב
        Assertions.assertTrue(actualBreadcrumbText.contains(expectedBreadcrumb),
                "שגיאה: הנתיב (Breadcrumb) בדף '" + subMenuName + "' לא מכיל '" + expectedBreadcrumb + "'. נמצא: " + actualBreadcrumbText);
    }
}