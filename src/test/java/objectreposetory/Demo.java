package objectreposetory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
WebDriver driver;
Properties conpro;
@Test
public void loginmethod() throws Throwable, Throwable {
	conpro=new Properties();
	//load property file here
	conpro.load(new FileInputStream("Login.properties"));
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
 driver.get(conpro.getProperty("url"));
 driver.findElement(By.xpath(conpro.getProperty("Objuser"))).sendKeys("Admin");
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 driver.findElement(By.xpath(conpro.getProperty("objpass"))).sendKeys("Qedge123!@#");
 driver.findElement(By.xpath(conpro.getProperty("objlogin"))).click();
 driver.quit();
}

}
