package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePages {

    protected WebDriver driver;

    public BasePages(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}
