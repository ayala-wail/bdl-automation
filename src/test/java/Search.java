import PageObject.BtlBasePage;
import PageObject.HomePage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Search extends BaseTest {

    @Test
    @DisplayName("בדיקת חיפוש באתר")
    public void search() {
        // במידה ויש אובייקט של Report ב-BaseTest, נתעד תחילת טסט
        // test = extent.createTest("חיפוש: חישוב סכום דמי לידה ליום");

        String searchText = "חישוב סכום דמי לידה ליום";
        BtlBasePage page = new BtlBasePage(driver);

        System.out.println("מתחיל חיפוש עבור: " + searchText);
        page.searchClick(searchText);

        By heading = By.cssSelector("#results h2, .search-results-header, #mainContent h2");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(heading));

        String actual = headerElement.getText();
        String expected = "תוצאות חיפוש עבור " + searchText;

        System.out.println("כותרת שהתקבלה: " + actual);
        Assertions.assertEquals(expected, actual, "הכותרת בדף התוצאות לא נכונה!");
    }

    @Test
    @DisplayName("בדיקת ניווט לדף סניפים")
    public void branches() {
        HomePage homePage = new HomePage(driver);

        System.out.println("ניווט לדף סניפים...");
        BtlBasePage branchesPage = homePage.clickBanches();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement headerElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div.opener-bg h1, #mainContent h1")
                )
        );

        String header = headerElement.getText();
        String expectedHeader = "סניפים וערוצי שירות";

        System.out.println("כותרת דף סניפים: " + header);
        Assertions.assertTrue(header.contains(expectedHeader),
                "הכותרת שחזרה: " + header + " ולא '" + expectedHeader + "'");
    }

    @Test
    @DisplayName("בדיקת הצגת פרטי סניף")
    void testBranchInfoDisplay() {
        HomePage homePage = new HomePage(driver);
        BtlBasePage branchesPage = homePage.clickBanches();

        // טיפול בחלונות/טאבים
        String mainTab = driver.getWindowHandle();
        for(String handle : driver.getWindowHandles()) {
            if(!handle.equals(mainTab)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("בחירת סניף ראשון מהרשימה...");
        WebElement firstBranchLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a.SnifName, .snif-list-item a")
        ));
        firstBranchLink.click();

        // בדיקת פרטי הסניף
        WebElement detailsList = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("ul.SnifDetails, .branch-details-list")
        ));

        // בדיקה שהאלמנטים קיימים
        boolean addressExists = !detailsList.findElements(By.xpath(".//label[contains(text(),'כתובת')]")).isEmpty();
        boolean receptionExists = !detailsList.findElements(By.xpath(".//label[contains(text(),'קבלת קהל')]")).isEmpty();
        boolean phoneExists = !detailsList.findElements(By.xpath(".//label[contains(text(),'מענה טלפוני')]")).isEmpty();

        Assertions.assertTrue(addressExists, "לא נמצא טקסט 'כתובת' בפרטי הסניף");
        Assertions.assertTrue(receptionExists, "לא נמצא טקסט 'קבלת קהל' בפרטי הסניף");
        Assertions.assertTrue(phoneExists, "לא נמצא טקסט 'מענה טלפוני' בפרטי הסניף");
        System.out.println("כל פרטי הסניף מוצגים כראוי.");
    }
}