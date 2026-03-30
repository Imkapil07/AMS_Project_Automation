import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AMAutomation{
    public static void main(String[] args) {

        EdgeDriver d = new EdgeDriver();
        WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) d;

        try {
            d.get("https://corem-frontend.onrender.com");
            d.manage().window().maximize();

            d.findElement(By.id("email")).sendKeys("admin@attendance.com");
            d.findElement(By.id("password")).sendKeys("admin123");
            d.findElement(By.xpath("//button[text()='Sign In']")).click();
            System.out.println("Login successful.");

            // --- MACHINERY ---
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Machinery']"))).click();
            WebElement siteDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("machinery-site-select")));
            new Select(siteDropdown).selectByValue("2");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add')]"))).click();

            String filePath = "C:\\Users\\KapilRai(G10XIND)\\Downloads\\IMG-20260221-WA0014.jpg";
            d.findElement(By.cssSelector("input[type='file']")).sendKeys(filePath);
            d.findElement(By.xpath("//label[contains(.,'Code')]/following-sibling::input")).sendKeys("MACH022");
            d.findElement(By.xpath("//label[contains(.,'Name')]/following-sibling::input")).sendKeys("Excavator A1");
            d.findElement(By.xpath("//button[text()='Save & add to list']")).click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("modal-backdrop")));
            System.out.println("Machinery added successfully.");

            // --- SITES ---
            WebElement sitesTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sites']")));
            js.executeScript("arguments[0].click();", sitesTab);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create Site']"))).click();

            // Testing Cancel then Create (to handle your 'hold' issue)
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Cancel']"))).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("admin-modal-backdrop")));
            System.out.println("Site Modal Cancelled successfully.");

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create Site']"))).click();
            d.findElement(By.xpath("//label[text()='Name']/following-sibling::input")).sendKeys("New Project Site");
            d.findElement(By.xpath("//label[text()='Job code']/following-sibling::input")).sendKeys("JOB_AUTO_91");
            d.findElement(By.xpath("//label[text()='Address']/following-sibling::input")).sendKeys("Hsk, Bangalore");
            d.findElement(By.xpath("//button[text()='Create']")).click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("admin-modal-backdrop")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("alert-success")));
            System.out.println("Site created successfully.");

            // --- NOTICES ---
            WebElement noticesBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[normalize-space()='Notices']")));
            js.executeScript("arguments[0].click();", noticesBtn);

            WebElement newNoticeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[normalize-space()='New notice']")));
            js.executeScript("arguments[0].click();", newNoticeBtn);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("notice-create-msg"))).sendKeys("Automation Notice Content");
            d.findElement(By.xpath("//button[contains(text(),'Publish')]")).click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("alert-success")));
            System.out.println("Notice published successfully.");

            // --- USER MANAGEMENT (EMPLOYEE CREATE) ---
            WebElement userMgmtBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='User Management']")));
            js.executeScript("arguments[0].click();", userMgmtBtn);

            WebElement createUserBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create User']")));
            js.executeScript("arguments[0].click();", createUserBtn);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Employee ID']/following-sibling::input"))).sendKeys("EMP_111");
            d.findElement(By.xpath("//label[text()='Name']/following-sibling::input")).sendKeys("Automation User");
            d.findElement(By.xpath("//label[text()='Email']/following-sibling::input")).sendKeys("auto_111@attendance.com");
            d.findElement(By.xpath("//label[text()='Password']/following-sibling::input")).sendKeys("Test@123");

            new Select(d.findElement(By.xpath("//label[text()='Role']/following-sibling::select"))).selectByValue("EMPLOYEE");
            d.findElement(By.xpath("//label[text()='Address']/following-sibling::input")).sendKeys("Whitefield, Bangalore");
            d.findElement(By.xpath("//label[text()='Date of Birth']/following-sibling::input")).sendKeys("15-08-1995");
            new Select(d.findElement(By.xpath("//label[text()='Blood Group']/following-sibling::select"))).selectByValue("O_POSITIVE");
            d.findElement(By.xpath("//label[text()='Father Name']/following-sibling::input")).sendKeys("Senior Automation");
            d.findElement(By.xpath("//label[text()='Date of Joining']/following-sibling::input")).sendKeys("01-01-2024");
            d.findElement(By.xpath("//label[text()='Office Contact']/following-sibling::input")).sendKeys("9876543210");
            d.findElement(By.xpath("//label[text()='Identification Mark']/following-sibling::input")).sendKeys("None");

            WebElement submitUserBtn = d.findElement(By.xpath("//button[text()='Create' and @type='submit']"));
            js.executeScript("arguments[0].click();", submitUserBtn);

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("admin-modal-backdrop")));
            System.out.println("Employee created and saved successfully.");

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}