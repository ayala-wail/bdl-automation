package PageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

/**
 * Page Object representing the National Insurance Calculator page
 */
public class InsuranceCalculatorPage extends BasePages {
    @FindBy(id = "ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date")
    private WebElement birthDateInput;

    // בתוך InsuranceCalculatorPage.java
    @FindBy(xpath = "//input[contains(@id, 'StartNextButton') or @value='המשך']")
    private WebElement nextButton;

    @FindBy(id = "ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_GetNechut_1_lbl")
    private WebElement noDisabilityPension;

    @FindBy(css = "#mainContent div h1")
    private WebElement mainHeader;

    @FindBy(xpath = "//li[contains(text(), 'דמי ביטוח לאומי')]//strong")
    private WebElement insuranceFeeResult;

    @FindBy(xpath = "//li[contains(text(), 'דמי ביטוח בריאות')]//strong")
    private WebElement healthFeeResult;

    @FindBy(xpath = "//li[contains(text(), 'סך הכל דמי ביטוח לחודש')]//strong")
    private WebElement totalFeeResult;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Fill the birth date.
     */
    public void enterBirthDate(String birthDate) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(birthDateInput));
        birthDateInput.clear();
        birthDateInput.sendKeys(birthDate);
    }

    /**
     * Clicks on "Next" button.
     */
    public void clickNext() {
        nextButton.click();
    }

    /**
     * Selects 'No' for disability pension.
     */
    public void selectNoDisability() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(noDisabilityPension)).click();
    }

    /**
     * Returns the main header text.
     */
    public String getMainHeaderText() {
        return mainHeader.getText();
    }

    /**
     * Waits until main header contains the given text.
     */
    public void waitForHeaderText(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElement(mainHeader, text));
    }

    /**
     * Waits until the "no disability pension" option is available.
     */
    public void waitForNoDisabilityPension() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(noDisabilityPension));
    }

    /**
     * Waits until the insurance fee result is visible.
     */
    public void waitForInsuranceFeeResult() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(insuranceFeeResult));
    }

    /**
     * Gets the text result for National Insurance fee.
     */
    public String getInsuranceFeeText() {
        return insuranceFeeResult.getText();
    }

    /**
     * Gets the text result for Health Insurance fee.
     */
    public String getHealthFeeText() {
        return healthFeeResult.getText();
    }

    /**
     * Gets the text result for total monthly fee.
     */
    public String getTotalFeeText() {
        return totalFeeResult.getText();
    }
}