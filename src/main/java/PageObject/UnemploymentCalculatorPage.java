package PageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class UnemploymentCalculatorPage extends BasePages {

    @FindBy(xpath = "//input[contains(@id, 'PiturimDate_Date')]")
    private WebElement endWorkDateInput;

    @FindBy(xpath = "//h3[contains(text(), 'תוצאות החישוב')]")
    private WebElement resultsHeader;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void fillEndWorkDate(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(endWorkDateInput));
        endWorkDateInput.clear();
        endWorkDateInput.sendKeys(date);
    }

    public void fillAge() {
        WebElement ageLabel = driver.findElement(By.xpath("//label[contains(text(),'מעל 28')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", ageLabel);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ageLabel);
    }

    public void fillSalaries() {
        // מציאת השדות בצורה דינמית בכל קריאה למניעת StaleElement
        List<WebElement> inputs = driver.findElements(By.xpath("//input[contains(@id, 'Txt_Sallary')]"));
        for (WebElement input : inputs) {
            int randomSalary = ThreadLocalRandom.current().nextInt(6000, 15001);
            input.clear();
            input.sendKeys(String.valueOf(randomSalary));
        }
    }

    public boolean isResultsDisplayed() {
        try {
            return driver.findElement(By.xpath("//*[contains(text(), 'תוצאות החישוב') or contains(text(), 'פירוט חישוב')]")).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean hasAverageDailySalary() {
        return !driver.findElements(By.xpath("//label[contains(text(), 'שכר יומי ממוצע לצורך חישוב')]")).isEmpty();
    }

    public boolean hasDailyUnemploymentBenefit() {
        return !driver.findElements(By.xpath("//label[contains(text(), 'דמי אבטלה ליום')]")).isEmpty();
    }

    public boolean hasMonthlyUnemploymentBenefit() {
        return !driver.findElements(By.xpath("//label[contains(text(), 'דמי אבטלה לחודש')]")).isEmpty();
    }
}