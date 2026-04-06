//package pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class HomePage {
//WebDriver driver;
//WebDriverWait wk;
//public HomePage(WebDriver driver)
//{
//	this.driver=driver;
//	wk=new WebDriverWait(driver,Duration.ofSeconds(10));
//	
//	PageFactory.initElements(driver, this);
//}
//@FindBy(id="page-loader")
//WebElement pageLoader;
//@FindBy(css="svg[data-testid='closeIcon']")WebElement wrong;
//
//public void waitForLoader() {
//    try {
//        wk.until(ExpectedConditions.invisibilityOf(pageLoader));
//    } catch (Exception e) {
//        // loader may disappear quickly
//    }
//}
//public void clickWrong() throws Exception
//{
//	waitForLoader();
//wk.until(ExpectedConditions.elementToBeClickable(wrong)).click();
//}
//}
package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @FindBy(css = "svg[data-testid='closeIcon']")
    WebElement wrongBtn;

    @FindBy(xpath = "//p[text()='One way']")
    WebElement oneWay;
    @FindBy(id = "page-loader")
	WebElement pageLoader;


    // Wait for element to be clickable before clicking
    public void clickBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(wrongBtn));
        wrongBtn.click();
    }

    public void clickOneWay() {
        wait.until(ExpectedConditions.elementToBeClickable(oneWay));
        oneWay.click();
    }

	public void waitForLoader() {
		try {
			wait.until(ExpectedConditions.invisibilityOf(pageLoader));
		} catch (Exception e) {
			// loader may disappear quickly
		}
	}

    // Wait for element to be visible
    public void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    

}