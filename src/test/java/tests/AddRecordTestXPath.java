package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddRecordTestXPath {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    private void jsSet(WebElement el, String val) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='" + val + "';", el);
    }

    @Test
    public void addRecordTest() {

        driver.get("https://demoqa.com/webtables");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String expectedFirstName = "Cagla";
        String expectedLastName = "Logoglu";
        String expectedEmail = "cagla@test.com";
        String expectedAge = "30";
        String expectedSalary = "9000";
        String expectedDept = "QA";

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,300)");


        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@id='addNewRecordButton']"))).click();


        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='firstName']")));
        WebElement lastName = driver.findElement(By.xpath("//input[@id='lastName']"));
        WebElement email = driver.findElement(By.xpath("//input[@id='userEmail']"));
        WebElement age = driver.findElement(By.xpath("//input[@id='age']"));
        WebElement salary = driver.findElement(By.xpath("//input[@id='salary']"));
        WebElement dept = driver.findElement(By.xpath("//input[@id='department']"));

        jsSet(firstName, expectedFirstName);
        jsSet(lastName, expectedLastName);
        jsSet(email, expectedEmail);
        jsSet(age, expectedAge);
        jsSet(salary, expectedSalary);
        jsSet(dept, expectedDept);


        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");

        WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("searchBox")));

        searchBox.sendKeys(expectedEmail);


        By emailLocator = By.xpath("//div[@role='rowgroup']//div[text()='" + expectedEmail + "']");
        WebElement addedEmailCell = wait.until(ExpectedConditions.visibilityOfElementLocated(emailLocator));

        WebElement addedName = addedEmailCell.findElement(By.xpath("./../div[1]"));
        Assert.assertEquals(addedName.getText(), expectedFirstName, "Kayıt EKLENMEDİ veya bulunamadı!");

        searchBox.clear();

        addedEmailCell.findElement(By.xpath("./../div/span[@title='Edit']")).click();

        String updatedFirstName = "Cagla2";

        WebElement editFirst = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='firstName']")));

        jsSet(editFirst, updatedFirstName);

        driver.findElement(By.id("submit")).click();

        searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("searchBox")));
        searchBox.sendKeys(updatedFirstName);

        WebElement updatedName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='rowgroup']//div[text()='" + updatedFirstName + "']")
        ));

        Assert.assertEquals(updatedName.getText(), updatedFirstName, "Kayıt GÜNCELLENMEDİ!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}