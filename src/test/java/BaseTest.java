import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeAll
    static void startTest() {
        System.out.println("--- Starting Test Suite Execution ---");

        // הגדרת הדו"ח (Extent Reports)
        ExtentSparkReporter spark = new ExtentSparkReporter("Reports/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterAll
    static void endTest() {
        System.out.println("--- Ending Test Suite Execution ---");
        // סגירת הדו"ח ושמירתו
        if (extent != null) {
            extent.flush();
        }
    }

    @BeforeEach
    void loadDriver(TestInfo testInfo) {
        // יצירת טסט חדש בדו"ח עבור כל בדיקה
        test = extent.createTest(testInfo.getDisplayName());

        String webType = System.getProperty("WebType", "chrome");

        if (webType.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            test.info("Browser started: Edge");
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            test.info("Browser started: Chrome");
        }

        driver.manage().window().maximize();
        driver.get("https://www.btl.gov.il/Pages/default.aspx");
        test.info("Navigated to: " + driver.getCurrentUrl());
    }

    @AfterEach
    void closeDriver() {
        if (driver != null) {
            driver.quit();
            test.info("Browser closed");
        }
    }

    // מנגנון צילום מסך אוטומטי במקרה של כישלון
    @RegisterExtension
    TestWatcher watcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            String testName = context.getDisplayName();
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String screenshotName = testName + "_" + timestamp + ".png";

            try {
                // יצירת תיקיית Screenshots אם היא לא קיימת
                Path path = Paths.get("Reports/Screenshots");
                if (!Files.exists(path)) {
                    Files.createDirectories(path);
                }

                // ביצוע צילום המסך
                File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                Path destination = path.resolve(screenshotName);
                Files.copy(source.toPath(), destination);

                // הוספת צילום המסך והשגיאה לדו"ח ה-Extent
                test.fail("Test Failed: " + cause.getMessage());
                test.addScreenCaptureFromPath("Screenshots/" + screenshotName);

                System.out.println("Screenshot saved: " + destination.toAbsolutePath());
            } catch (Exception e) {
                System.out.println("Failed to capture screenshot: " + e.getMessage());
            }
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            test.pass("Test passed successfully");
        }
    };
}