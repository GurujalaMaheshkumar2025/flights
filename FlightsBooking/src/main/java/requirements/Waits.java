package requirements;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {
WebDriver driver;
WebDriverWait wt;
public Waits(WebDriver driver)
{
	this.driver=driver;
	
}
public void explicitwait()
{
	wt=new WebDriverWait(driver,Duration.ofSeconds(10));
}
public void implicitwait() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
public void threadsleep() throws Exception
{
	Thread.sleep(2000);
}
}
