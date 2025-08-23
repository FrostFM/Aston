package Lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.testng.AssertJUnit.assertTrue;

public class MtsByTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.mts.by/");
        WebElement cookieAgreeButton = driver.findElement(By.xpath("//*[@id=\"cookie-agree\"]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(cookieAgreeButton).click().perform();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testNameBlock() {
        WebElement paySection = driver.findElement(By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div"));
        WebElement titleElement = paySection.findElement(By.xpath("./h2"));

        String actualTitle = titleElement.getText().replaceAll("\\s+", " ").trim();
        String expectedTitle = "Онлайн пополнение без комиссии";
        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @Test
    public void testPaymentLogos() {
        String[] logoXPaths = {
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[1]/img",
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[2]/img",
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[3]/img",
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[4]/img",
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[5]/img"
        };

        for (int i = 0; i < logoXPaths.length; i++) {
            try {
                WebElement logo = driver.findElement(By.xpath(logoXPaths[i]));
                assertTrue("Логотип " + (i + 1) + " не отображается.", logo.isDisplayed());
            } catch (org.openqa.selenium.NoSuchElementException e) {
                // Если элемент не найден, то тест падает с сообщением
                throw new AssertionError("Логотип " + (i + 1) + " не найден на странице.");
            }
        }
    }

    @Test
    public void testMoreAboutService() {
        WebElement link = driver.findElement(By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div/a"));
        String url = link.getAttribute("href");
        System.out.println("Ссылка «Подробнее о сервисе»: " + url);

        if (url != null && !url.isEmpty()) {
            driver.navigate().to(url);
            // Ожидание полной загрузки страницы (можно использовать WebDriverWait)
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.urlToBe(url));

            String currentUrl = driver.getCurrentUrl();
            String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

            if (currentUrl.equals(expectedUrl)) {
                System.out.println("Страница успешно загрузилась: " + currentUrl);
            } else {
                System.out.println("Загружена неправильная страница: " + currentUrl);
            }
        } else {
            System.out.println("Ссылка «Подробнее о сервисе» не содержит URL.");
        }
    }

    @Test
    public void testFillFieldsAndContinue() {
        WebElement phoneField = driver.findElement(By.xpath("//*[@id=\"connection-phone\"]"));
        phoneField.clear();
        phoneField.sendKeys("297777777");
        System.out.println("Поле с номером заполнено: 297777777");
        WebElement sumField = driver.findElement(By.xpath("//*[@id=\"connection-sum\"]"));
        sumField.clear();
        sumField.sendKeys("200");
        System.out.println("Поле с суммой заполнено: 200");
        WebElement emailField = driver.findElement(By.xpath("//*[@id=\"connection-email\"]"));
        emailField.clear();
        emailField.sendKeys("test@gmail.com");
        System.out.println("Поле с email заполнено: test@gmail.com");
        WebElement continueButton = driver.findElement(By.xpath("//*[@id=\"pay-connection\"]/button"));
        continueButton.click();
        System.out.println("Кнопка Продолжить нажата");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement popup = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/app-root/div")));
            if (popup.isDisplayed()) {
                System.out.println("Всплывающее окно успешно открылось.");
            } else {
                System.out.println("Всплывающее окно не отображается.");
            }
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Всплывающее окно не обнаружено");
        }
    }
}