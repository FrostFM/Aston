package Lesson_10;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainPage {
    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    private By cookieAgreeButton = By.xpath("//*[@id=\"cookie-agree\"]");
    private By paySectionLocator = By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div");
    private String logoXPathTemplate = "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[2]/ul/li[%d]/img";
    private By moreAboutLink = By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div/a");
    private By phoneField = By.xpath("//*[@id=\"connection-phone\"]");
    private By sumField = By.xpath("//*[@id=\"connection-sum\"]");
    private By emailField = By.xpath("//*[@id=\"connection-email\"]");
    private By continueButton = By.xpath("//*[@id=\"pay-connection\"]/button");

    // Методы
    public void acceptCookies() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(cookieAgreeButton));
            cookieBtn.click();
        } catch (TimeoutException e) {
            System.out.println("Кнопка согласия cookie не найдена или уже исчезла");
        }
    }

    public String getTitleText() {
        WebElement paySection = driver.findElement(paySectionLocator);
        WebElement title = paySection.findElement(By.xpath("./h2"));
        return title.getText().replaceAll("\\s+", " ").trim();
    }

    public boolean isLogoDisplayed(int index) {
        String logoXPath = String.format(logoXPathTemplate, index);
        try {
            WebElement logo = driver.findElement(By.xpath(logoXPath));
            return logo.isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    public String getMoreAboutLink() {
        WebElement link = driver.findElement(moreAboutLink);
        return link.getAttribute("href");
    }

    public void navigateToMoreAboutPage() {
        WebElement link = driver.findElement(moreAboutLink);
        String url = link.getAttribute("href");
        driver.navigate().to(url);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(url));
    }

    public void fillPhone(String phone) {
        WebElement phoneInput = driver.findElement(phoneField);
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }

    public void fillSum(String sum) {
        WebElement sumInput = driver.findElement(sumField);
        sumInput.clear();
        sumInput.sendKeys(sum);
    }

    public void fillEmail(String email) {
        WebElement emailInput = driver.findElement(emailField);
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void clickContinue() {
        WebElement btn = driver.findElement(continueButton);
        btn.click();
    }

    public void selectPaymentType(String typeName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[1]/div[1]/div[2]/button")
        ));
        dropdownButton.click();

        String xpathOption = String.format(
                "//*[@id=\"pay-section\"]/div/div/div[2]/section/div/div[1]/div[1]/div[2]/ul/li[p/text()='%s']", typeName);
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathOption)));
        option.click();
    }

    public String getPhoneNumberFromPopup() {
        WebElement iframeElement = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(By.cssSelector("iframe.bepaid-iframe")));
        driver.switchTo().frame(iframeElement);
        WebElement popup = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/div/div[2]/span")));
        String text = popup.getText();
        driver.switchTo().defaultContent();

        Pattern pattern = Pattern.compile("Номер:(\\d+)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            String fullNumber = matcher.group(1);
            if (fullNumber.length() >= 9) {
                return fullNumber.substring(fullNumber.length() - 9);
            } else {
                return fullNumber;
            }
        } else {
            throw new RuntimeException("Номер не найден в тексте: " + text);
        }
    }

    public boolean isSumPresent(String expectedSum) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe.bepaid-iframe")));

        try {
            WebElement sumElement1 = driver.findElement(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/div/div[1]/div[1]/span"));
            String sumText1 = sumElement1.getText().replaceAll("\\s+", "").trim();

            WebElement buttonElement = driver.findElement(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/button"));
            String sumText2 = buttonElement.getText().replaceAll("\\s+", "").trim();

            String amount1 = extractNumber(sumText1);
            String amount2 = extractNumber(sumText2);

            boolean isInSum1 = amount1.contains(expectedSum);
            boolean isInSum2 = amount2.contains(expectedSum);

            return isInSum1 && isInSum2;
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    private String extractNumber(String text) {
        Pattern pattern = Pattern.compile("(\\d+[.,]?\\d*)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1);
        } else {
            throw new RuntimeException("Не удалось найти число в тексте: " + text);
        }
    }

    public Map<String, String> getPlaceholdersFromPopup() {
        Map<String, String> placeholders = new HashMap<>();
        WebElement iframeElement = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(By.cssSelector("iframe.bepaid-iframe")));
        driver.switchTo().frame(iframeElement);
        try {
            placeholders.put("cardNumber", getLabelText(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[1]/app-input/div/div/div[1]/label")));
            placeholders.put("expiry", getLabelText(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[2]/div[1]/app-input/div/div/div[1]/label")));
            placeholders.put("cvc", getLabelText(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[2]/div[3]/app-input/div/div/div[1]/label")));
            placeholders.put("name", getLabelText(By.xpath("/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[3]/app-input/div/div/div[1]/label")));
        } finally {
            driver.switchTo().defaultContent();
        }
        return placeholders;
    }

    private String getLabelText(By locator) {
        WebElement label = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        return label.getText().trim();
    }


    public boolean arePaymentLogosPresent() {
        try {
            WebElement iframeElement = new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector("iframe.bepaid-iframe")));
            driver.switchTo().frame(iframeElement);

            String[] logoXPaths = {
                    "/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[1]/app-input/div/div/div[2]/div/div/img[1]",
                    "/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[1]/app-input/div/div/div[2]/div/div/img[2]",
                    "/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[1]/app-input/div/div/div[2]/div/div/img[3]",
                    "/html/body/app-root/div/div/div/app-payment-container/section/div/app-card-page/div/div[1]/app-card-input/form/div[1]/div[1]/app-input/div/div/div[2]/div/div/div"
            };
            for (String xpath : logoXPaths) {
                List<WebElement> elements = driver.findElements(By.xpath(xpath));
                if (elements.isEmpty() || !elements.get(0).isDisplayed()) {
                    return false;
                }
            }
            return true;
        } finally {
            driver.switchTo().defaultContent();
        }
    }
}

