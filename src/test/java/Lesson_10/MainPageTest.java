package Lesson_10;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.mts.by/");
        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    @DisplayName("Проверка названия блока - Онлайн пополнение без комиссии")
    public void testNameBlock() {
        String actualTitle = mainPage.getTitleText();
        String expectedTitle = "Онлайн пополнение без комиссии";
        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @Test
    @DisplayName("Проверка логтипов платежных систем")
    public void testPaymentLogos() {
        for (int i = 1; i <= 5; i++) {
            Assertions.assertTrue(mainPage.isLogoDisplayed(i), "Логотип " + i + " не отображается.");
        }
    }

    @Test
    @DisplayName("Проверка ссылки Подробнее о сервисе")
    public void testMoreAboutService() {
        String url = mainPage.getMoreAboutLink();
        System.out.println("Ссылка «Подробнее о сервисе»: " + url);
        if (url != null && !url.isEmpty()) {
            mainPage.navigateToMoreAboutPage();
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
    @DisplayName("Проверка заполнения полей и кнопки Продолжить")
    public void testFillFieldsAndContinue() {
        mainPage.fillPhone("297777777");
        mainPage.fillSum("200");
        mainPage.fillEmail("test@gmail.com");
        System.out.println("Поля заполнены");
        mainPage.clickContinue();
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

    @Test
    @DisplayName("Проверка плэйсхоллдеров в форме Услуги связи")
    public void testUslugiSvyaziPlaceholders() {
        mainPage.selectPaymentType("Услуги связи");
        checkPlaceholders();
    }

    @Test
    @DisplayName("Проверка плэйсхоллдеров в форме Домашний интернет")
    public void testDomashniyInternetPlaceholders() {
        mainPage.selectPaymentType("Домашний интернет");
        checkPlaceholders();
    }

    @Test
    @DisplayName("Проверка плэйсхоллдеров в форме Рассрочка")
    public void testRassrochkaPlaceholders() {
        mainPage.selectPaymentType("Рассрочка");
        checkPlaceholders();
    }

    @Test
    @DisplayName("Проверка плэйсхоллдеров в форме Задолженность")
    public void testZadolzhennostPlaceholders() {
        mainPage.selectPaymentType("Задолженность");
        checkPlaceholders();
    }

    private void checkPlaceholders() {
        Assertions.assertEquals("Номер абонента", driver.findElement(By.xpath("//*[@id=\"internet-phone\"]")).getAttribute("placeholder"));
        Assertions.assertEquals("Сумма", driver.findElement(By.xpath("//*[@id=\"internet-sum\"]")).getAttribute("placeholder"));
        Assertions.assertEquals("E-mail для отправки чека", driver.findElement(By.xpath("//*[@id=\"internet-email\"]")).getAttribute("placeholder"));
    }

    @Test
    @DisplayName("Проверка, что номер в окне содержит введённый номер и сумма присутствует в отображаемых данных")
    public void testPhoneNumberInPopup() {
        String phoneNumber = "297777777";
        String sum = "200";
        String email = "test@gmail.com";

        mainPage.fillPhone(phoneNumber);
        mainPage.fillSum(sum);
        mainPage.fillEmail(email);
        mainPage.clickContinue();

        String numberInPopup = mainPage.getPhoneNumberFromPopup();
        Assertions.assertTrue(numberInPopup.contains(phoneNumber), "В номере из окна не найден ожидаемый номер");

        Assertions.assertTrue(mainPage.isSumPresent(sum), "Ожидаемая сумма не найдена в отображаемых данных");

        Map<String, String> placeholders = mainPage.getPlaceholdersFromPopup();

        Assertions.assertEquals("Номер карты", placeholders.get("cardNumber"));
        Assertions.assertEquals("Срок действия", placeholders.get("expiry"));
        Assertions.assertEquals("CVC", placeholders.get("cvc"));
        Assertions.assertEquals("Имя и фамилия на карте", placeholders.get("name"));

        Assertions.assertTrue(mainPage.arePaymentLogosPresent(), "Логотипы платежных систем не найдены или не отображаются");
    }
}