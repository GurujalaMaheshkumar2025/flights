package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightsPage {

    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
        js = (JavascriptExecutor) driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ✅ FROM CITY (NO LIST, NO STALE)
    public void clickwherefrom(String from) {

        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Where from?']")
            )
        );

        input.clear();
        input.sendKeys(from);

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='airportList']//li[contains(.,'" + from + "')]")
            )
        );

        option.click();
    }

    // ✅ TO CITY (NO LIST, NO STALE)
    public void clickwhereto(String to) {

        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Where to?']")
            )
        );

        input.clear();
        input.sendKeys(to);

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='airportList']//li[contains(.,'" + to + "')]")
            )
        );

        option.click();
    }

    // ✅ CLICK SEARCH
    public void clicksearchFlight() {

        WebElement search = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//h4[text()='Search flights']")
            )
        );

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", search);
        search.click();
    }
}