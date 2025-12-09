import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Standalone {
	static WebDriver driver;
	static String nodeURL;

	public static void main(String[] args) throws MalformedURLException {
		nodeURL="http://172.19.35.44:4444/wd/hub";
		DesiredCapabilities capabilities=new DesiredCapabilities();
		capabilities.setBrowserName("msedge");
		capabilities.setPlatform(Platform.WINDOWS);
		driver=new RemoteWebDriver(new URL(nodeURL),capabilities);
		driver.get("http://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register")).click();
		System.out.println(driver.getTitle());
		driver.quit();

	}

}
