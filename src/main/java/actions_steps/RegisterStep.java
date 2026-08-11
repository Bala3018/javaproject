package actions_steps;

import java.io.IOException;

import pages.RegisterPage;
import utils.WebTest;





public class RegisterStep {
	RegisterPage reg=new RegisterPage(WebTest.driver);
	public void namesdetails() throws IOException {
		reg.openUrl();
		reg.firstname();
		
	}
	public void namesdetail2() throws IOException {
		reg.lastname();
		reg.gender();
	}
	

}
