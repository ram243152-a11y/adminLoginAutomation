package Admin;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminLoginUser {

    public static void main(String[] args) {

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Eier\\Downloads\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        // Maximize window and set waits
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // --- Step 1: Open login page ---
        driver.get("https://kartikenterprises.xtrazcon.com/login/admin");

        // --- Step 2: Login ---
        driver.findElement(By.id("username")).sendKeys("super_admin");
        driver.findElement(By.id("password")).sendKeys("12345678");
        driver.findElement(By.id("form_submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // --- Step 3: Handle popup automatically ---
        try {
            // Wait up to 5 seconds for "OK" button in popup
            WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']"))
            );
            okButton.click();
            System.out.println("⚠️ Password warning popup detected and closed.");
        } catch (Exception e) {
            System.out.println("✅ No popup detected, continuing...");
        }

        // --- Step 4: Wait for dashboard to load ---
        wait.until(ExpectedConditions.urlContains("admin-dashboard"));

        // --- Step 5: Click on "Users Manage" ---
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//span[normalize-space()='Users Manage']"))
        ).click();

        System.out.println("✅ Successfully logged in and clicked on 'Users Manage'.");

        // Optional: close browser
        // driver.quit();
    }
}