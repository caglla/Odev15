package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ClickButtonTestXPath {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--remote-allow-origins=*");
        opt.addArguments("--start-maximized");

        driver = new ChromeDriver(opt);
    }

    @Test
    public void clickButtonTest() {

        driver.get("https://demoqa.com/elements");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement buttonsMenu =
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id='item-4']")));
        buttonsMenu.click();


        WebElement clickMeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click Me']"))
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickMeBtn);

        clickMeBtn.click();


        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='dynamicClickMessage']"))
        );


        Assert.assertEquals(message.getText(), "You have done a dynamic click",
                "Click mesajı gelmedi!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

