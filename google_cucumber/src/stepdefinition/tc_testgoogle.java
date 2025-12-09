package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc_testgoogle {
		WebDriver driver;
		WebElement search;

	@Given("the user in the google page")
	public void the_user_in_the_google_page() {
		driver = new EdgeDriver();
		driver.get("https://www.google.com/");
	    
	}
	@When("he enters the {string} to search and submits")
	public void he_enters_the_to_search_and_submits(String words) {
		search=driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
		search.sendKeys(words);
		System.out.println("The keywords are " + words);
		
	   
	}
	@Then("the user clicks the first link")
	public void the_user_clicks_the_first_link()  throws InterruptedException {
	    search.sendKeys(Keys.ENTER);
	    Thread.sleep(4000);
	    driver.quit();
	}




}
