package oct27;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class Advancereports {
	WebDriver driver;
	ExtentReports Reports=new ExtentReports("./target/ExtentReports/Demo.html");
	ExtentTest logging;
	@BeforeMethod
	public void setup(){
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
	}
	@Test
	public void passtest() {
		logging=Reports.startTest("test is passed");
		logging.assignAuthor("shabbeer");
		String Expected="gmail";
		String Actual=driver.getTitle();
		logging.log(LogStatus.INFO,Expected+"  "+ Actual);
		if(Actual.equalsIgnoreCase(Expected)) {
			logging.log(LogStatus.PASS, "title is matching");
		}
		else {
			logging.log(LogStatus.FAIL, "title is not matching");
		}
	}
	@Test
	public void failtest() {
		logging=Reports.startTest("test is failed");
		logging.assignAuthor("shabbeer");
		String Expected="google";
		String Actual=driver.getTitle();
		logging.log(LogStatus.INFO,Expected+"  "+ Actual);
		if(Actual.equalsIgnoreCase(Expected)) {
			logging.log(LogStatus.PASS, "title is matching");
	}
		else {
			logging.log(LogStatus.FAIL, "Title is matching");
		}
	}
	@AfterMethod
	public void teardown() {
		Reports.endTest(logging);
		Reports.flush();
		driver.quit();
	}
}
