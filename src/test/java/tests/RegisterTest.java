package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import actions_steps.RegisterStep;
import utils.WebTest;



public class RegisterTest extends WebTest {
	@Test
	public void register() throws IOException {

		RegisterStep obj=new RegisterStep();
		obj.namesdetails();
		obj.namesdetail2();
	
	}
}
