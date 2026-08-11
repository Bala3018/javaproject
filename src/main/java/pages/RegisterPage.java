package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WebPage;



public class RegisterPage extends WebPage {
public RegisterPage(WebDriver driver) {
	super(driver);
}
	public void openUrl() throws IOException {
		getUrl();
	}
	public void firstname() throws IOException {
		enter(By.xpath("//input[@placeholder='First Name']"),"mark","firstname");
		
	}
	public void lastname() throws IOException {
		enter(By.xpath("//input[@ng-model='LastName']"),"antony","lastname");
	}
	public void gender() throws IOException {
		click(By.xpath("//input[@value='Male']"),"male");
	}

}
