package utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Driver;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class WebTest {
	public static WebDriver driver;
	public static ExtentTest test;  // common variable  for report 
	static ExtentReports report;
@BeforeSuite
	public void setup() throws MalformedURLException {
	String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	report = new ExtentReports(System.getProperty("user.dir")+"\\reports\\ExtentReportResults"+timestamp+".html"); 
	test = report.startTest("Demotour");
	ChromeOptions ch=new ChromeOptions();
	
		driver =new RemoteWebDriver(new URL("http://localhost:4444"),ch);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
@AfterSuite
	public void teardown() {
		driver.close();
		driver.quit();
		report.endTest(test);
		report.flush();

}
}