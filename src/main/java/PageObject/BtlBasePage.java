package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BtlBasePage extends BasePages {

    @FindBy(id = "TopQuestions")
    private WebElement input;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement search;

    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    private WebElement branches;

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public void clickMenu(Menu menu) {
        WebElement button = driver.findElement(By.xpath(
                "//*[normalize-space(text())='" + menu.getMenuItem() + "']"));
        button.click();
    }

    public void clickSubMenu(String subMenu) {
        WebElement button = driver.findElement(By.xpath(
                "//*[normalize-space(text())='" + subMenu + "']"));
        button.click();
    }

    public void searchClick(String name) {
        input.clear();
        input.sendKeys(name);
        search.click();
    }

    public BtlBasePage clickBanches() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(branches)).click();
        return new BtlBasePage(driver);
    }
}
