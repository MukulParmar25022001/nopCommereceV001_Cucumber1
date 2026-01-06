package stepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class OrangeHrmSteps {
	
	WebDriver driver;
	@Given("I launch chrome browser")
	public void i_launch_chrome_browser() {
		// Write code here that turns the phrase above into concrete actions
		driver = new ChromeDriver();
	}

	@When("I open orange hrm homepage")
	public void i_open_orange_hrm_homepage() throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
	}

	@Then("I verify that the logo present on page")
	public void i_verify_that_the_logo_present_on_page() {
		// Write code here that turns the phrase above into concrete actions
		boolean status=driver.findElement(By.xpath("(//img[@alt='orangehrm-logo'])[2]")).isDisplayed();
		Assert.assertEquals(true, status);
	}

	@Then("close browser")
	public void close_browser() {
		// Write code here that turns the phrase above into concrete actions
		driver.close();
	}

}
