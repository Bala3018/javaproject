package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class WebPage {
	//public static WebDriver driver=WebTest.driver;
	WebDriver driver;
	public ExtentTest test=WebTest.test;
	public WebPage(WebDriver driver){
		this.driver=driver;
	}
	public void getUrl() throws IOException {
		try {
			driver.get("https://demo.automationtesting.in/Register.html");
			System.out.println("The web application was launched successfully");
			test.log(LogStatus.PASS,"The web application was launched successfully");
		}
		catch(Exception e) {
			System.out.println("the web application is not lanched");
			test.log(LogStatus.FAIL,"the web application is not lanched");
			String path=capture();
			test.log(LogStatus.FAIL,test.addScreenCapture(path));
		}
		
	}
	public  void click(By Locator,String name) throws IOException {
		try {
			driver.findElement(Locator).click();
			System.out.println(name +" is clicked");
			test.log(LogStatus.PASS,name + "is clicked");
		}
		catch(Exception e) {
			System.out.println("not clicked");
			test.log(LogStatus.FAIL,"not clicked");
			String path=capture();
			test.log(LogStatus.FAIL,test.addScreenCapture(path));
		}
		
		
	}
	public void enter(By Locator,String value,String name) throws IOException {
		try {
			clear(Locator,name);
			driver.findElement(Locator).sendKeys(value);
			System.out.println(name+"  is entered with "+value);
			test.log(LogStatus.PASS,name+"  is entered with "+value);
			
		}
		catch(Exception e) {
			System.out.println("not enterd");
			test.log(LogStatus.FAIL,"not entered");
			String path=capture();
			test.log(LogStatus.FAIL,test.addScreenCapture(path));
		}
		
	}
	public void clear(By Locator,String name) throws IOException {
		try {
			driver.findElement(Locator).clear();
			System.out.println(name+" is cleared");
			test.log(LogStatus.PASS,name+" is cleared");
		}
		catch(Exception e) {
			System.out.println("not cleard");
			test.log(LogStatus.FAIL,"not cleard");
			String path=capture();
			test.log(LogStatus.FAIL,test.addScreenCapture(path));
		}
	}
		public  String capture() throws IOException {
			String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	    	File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    	String path=System.getProperty("user.dir")+"\\reports\\error"+timestamp+".png";
	    	File Dest = new File(path);
	    	Files.copy(scrFile, Dest);
	    	return path;
	    	}
		
		
	}

