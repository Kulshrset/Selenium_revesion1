
package VWO_login;

//import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * TestNG + Selenium + Allure demo for VWO’s “Start a free trial” flow.
 *
 * <p>Key improvements over the original script:
 * <ul>
 *     <li>Uses WebDriverManager to fetch the correct ChromeDriver automatically.</li>
 *     <li>All flaky Thread.sleeps replaced with explicit waits.</li>
 *     <li>Selectors are more robust (CSS selectors, explicit link text, etc.).</li>
 *     <li>Negative‑email test aligns with the expected error message.</li>
 *     <li>Driver lifecycle handled in @BeforeMethod / @AfterMethod.</li>
 * </ul>
 */
public class partial_vwo2 {

    private WebDriver driver;
    private WebDriverWait wait;

    /** --------------------------------------------------------------------- *
     *  TestNG lifecycle – set up & tear‑down
     *  --------------------------------------------------------------------- */
    @BeforeMethod
    public void setUp() {
        // -----------------------------------------------------------------
        // 1️⃣  ChromeDriver handling – WebDriverManager does the heavy lifting
        // -----------------------------------------------------------------
       /// WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Global implicit wait (optional but handy for quick demos)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Explicit wait – reused throughout the test
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** --------------------------------------------------------------------- *
     *  Test: Verify the “Start a free trial” flow – negative email case
     *  --------------------------------------------------------------------- */
    @Owner("nishu")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that the free‑trial link works and that an invalid email triggers the proper error.")
    @Test
    public void testPartialLinkAndInvalidEmail() {
        // --------------------------------------------------------------
        // 1️⃣  Open VWO login page
        // --------------------------------------------------------------
        driver.get("https://app.vwo.com/#/login");

        // --------------------------------------------------------------
        // 2️⃣  Click the “Start a free trial” link (partial link text works)
        // --------------------------------------------------------------
        WebElement startFreeTrialLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.partialLinkText("Start a free trial")
                )
        );
        startFreeTrialLink.click();

        // --------------------------------------------------------------
        // 3️⃣  Verify that we are on the correct URL (dash, not underscore)
        // --------------------------------------------------------------
        wait.until(ExpectedConditions.urlContains("free-trial"));
        Assert.assertTrue(driver.getCurrentUrl().contains("free-trial"),
                "URL should contain “free-trial” after clicking the link but was: " + driver.getCurrentUrl());

        // --------------------------------------------------------------
        // 4️⃣  Fill in the form – deliberately use an **invalid** email
        // --------------------------------------------------------------
        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("page-v1-step1-email"))
        );
        // NOTE: The original script used a valid e‑mail which would never trigger the
        //       “invalid e‑mail” error. We purposefully supply a bad address:
        emailField.clear();
        emailField.sendKeys("invalid-email"); // not a proper e‑mail format

        // --------------------------------------------------------------
        // 5️⃣  Check the GDPR consent checkbox (name attribute is correct)
        // --------------------------------------------------------------
        WebElement gdprCheckbox = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("gdpr_consent_checkbox"))
        );
        gdprCheckbox.click();

        // --------------------------------------------------------------
        // 6️⃣  Click the form's “Continue” / “Submit” button.
        // --------------------------------------------------------------
        // There are many <button> tags on the page – the one we need has
        // type="submit". Using a CSS selector removes the ambiguity.
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")
                )
        );
        continueBtn.click();

        // --------------------------------------------------------------
        // 7️⃣  Verify the inline validation error for the e‑mail field.
        // --------------------------------------------------------------
        // The error message is wrapped in a <span> (or <div>) with class
        // “invalid-reason”. Using a CSS selector works even when the element
        // carries multiple classes (e.g. "invalid-reason error").
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".invalid-reason"))
        );
        String actualError = errorMsg.getText().trim(); // trim to avoid stray whitespace

        String expectedError = "The email address you entered is incorrect.";
        Assert.assertEquals(actualError, expectedError,
                "The email validation message is not as expected.");

        // --------------------------------------------------------------
        // Optional – capture screenshot for Allure (if you have the attachment code)
        // --------------------------------------------------------------
        // Allure.addAttachment("Final page screenshot", "image/png", ((TakesScreenshot) driver)
        //        .getScreenshotAs(OutputType.BYTES), ".png");
    }
}

