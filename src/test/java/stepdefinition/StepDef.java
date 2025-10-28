package stepdefinition;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.AddNewCustomer;
import pageobjects.LoginPage;
import pageobjects.SearchCustomerByEmail;
import pageobjects.SearchCustomerByName;
import utilities.ReadConfig;

public class StepDef extends BaseClass 
{
    // @Before (  1)scenario hook => when use it only then it comes under scenario hook )
	@Before (order = 2)//2) this called step hooks  // like priority from TestNG 
	public void setup() throws Throwable
	{	
		rc = new ReadConfig();
		log = LogManager.getLogger("StepDef"); // log4j2 added				

		String browser1 = rc.getBrowser();
		
		switch (browser1.toLowerCase())
		{
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			log.info("Chrome driver executed..");
			break;
		
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			log.info("EdgeDriver executed..");			
			break;
		
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			log.info("Firefox driver executed..");			
			break;

		default:driver=null;
		log.error("Pls enter valid browser...");
			break;
		}
				
		log.info("Browser is loaunched for demo");
		
	}
/*	
	@Before(order = 1)  //(@sanity)=> 3)this called conditional hook = this for specific scenario like we allow for now sanity it comes under conditional hook
	public void setup1()
	{
		System.out.println("Browser is loaunched 2 for demo");
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
*/	
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser()
	{
	   lp = new LoginPage(driver);
	   anc = new AddNewCustomer(driver);
	   scbe = new SearchCustomerByEmail(driver);
	   scbn = new SearchCustomerByName(driver);
	   log.info("User launch Chrome browser.");
	}

	@When("User open URL {string}")
	public void user_open_url(String url) 
	{
	    driver.get(url);
	    log.info("User opened URL");
	}

    /// =======> Logging Feature <==========
	
	@When("User enters Email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) 
	{
	    lp.enterEmail(email);
	    lp.enterPass(password);
	    log.info("User entered emailid and password");
	}

	@When("click on login button")
	public void click_on_login_button() 
	{
	  lp.clickloginbtn();
	  log.info("User clicked on login button");
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String expTitle) 
	{
	   String acttitle = driver.getTitle();
	   if(acttitle.equalsIgnoreCase(expTitle))
	   {
		   Assert.assertTrue(true);
		   log.info("Page title matched");
	   }
	   else
	   {
		   Assert.assertTrue(false);
		   log.error("Page title not mached..");
	   }
	   log.info("User successfully logged");
		try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	 }

	@When("User should click on logout link")
	public void user_should_click_on_logout_link()
	{
		lp.clicklogoutbtn();
		log.info("User clicked on logout button");
	}

    /// =======> Customer Creation ( Add New Customer ) <==========
	
	@Then("User can view Dashboard")
	public void user_can_view_dashboard()
	{
	    String acttitle = anc.getPageTitle();
	    String exptitle = "Dashboard / nopCommerce administration";
	    if(acttitle.equalsIgnoreCase(exptitle))
	    {
	    	Assert.assertTrue(true);
	    	log.info("Dashboard page title matched..");
	    }
	    else
	    {
	    	Assert.assertTrue(false);
	    	log.error("Dashboard page title not matched..");
	    }
	}

	@When("User click on customer menu")
	public void user_click_on_customer_menu() 
	{
        anc.clickOnCustomerMenu();
        log.info("User clicked on customer menu");
        try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@When("Click on customer menu option")
	public void click_on_customer_menu_option() 
	{
	    anc.clickOnCustomerOptionMenu();
	    log.info("User clicked on customer submenu option...");
	}

	@When("click on add new button")
	public void click_on_add_new_button()
	{
	    anc.clickOnAddNewBtn();
	    log.info("User clicked on Add new Button...");
	    try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@Then("User can view Add a new customer page")
	public void user_can_view_add_a_new_customer_page() 
	{
	    String actTitle = anc.getPageTitle();
	    String expTitle = "Add a new customer / nopCommerce administration";
	    
	    if(actTitle.equalsIgnoreCase(expTitle))
	    {
	    	Assert.assertTrue(true);
	    	log.info("Add page title matched...");
	    }
	    else
	    {
	    	Assert.assertTrue(false);
	    	log.error("Add page title not matched...");
	    }
	    try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@When("User enter customer information")
	public void user_enter_customer_information() 
	{
    	log.info("User start adding information...");

		 anc.enterEmailaddress(creatingEmailId()+"@gmail.com");
		 anc.enterPassword("HBYo@123");
		 anc.enterFirstName("Aqlpha");
		 anc.enterlastName("Bheta");
		 anc.enterSelectGender("Male");
		 anc.enterComapanyName("DCA");
		 anc.selecttaxbox();
		 //anc.selectNewsLetter();
		 //anc.selectCustomerRole("Guests");
		 anc.selectVendorOption("Vendor 2");
		 anc.selectActive(true);
		 anc.selectChangePassword();
		 anc.enterAdminComment("Yes!! ABq Admin Content A Created");
		 
	     log.info("User added all information successfully.");
		
	}

	@When("Click on save button")
	public void click_on_save_button() 
	{
	    anc.saveCustomerForm();
    	log.info("User clicked on Save Button...");
	    try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String expMsg) 
	{
		String bodyTagText = driver.findElement(By.tagName("body")).getText();;
		
		if(bodyTagText.contains(expMsg))
	    {
	    	Assert.assertTrue(true);
	    	log.info("User added new customer successfully and get success message..");
	    }
	    else
	    {
	    	Assert.assertTrue(false);
	    	log.info("Success message not displayed may error occure during adding new customer");
	    }
	    
	}
	
	// Search Customer by email 
	
	@When("Enter customer email")
	public void enter_customer_email() 
	{
	    scbe.enterEmailadd("StNameqw@gmail.com");
	    log.info("User entered email address to search exixtin user mail id");
	    try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@When("User click on search button")
	public void user_click_on_search_button() 
	{
	   scbe.clickOnSearchBtn();
	   log.info("User clicked on search button...");
	   try 
			{
				Thread.sleep(2000);
			} 
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
	   
	}

	@Then("User should found email in the search table")
	public void user_should_found_email_in_the_search_table() 
	{
	   boolean result = scbe.validateSearchEmail("StNameqw@gmail.com");
	   
	   if(result == true)
	   {
		   Assert.assertTrue(true);
		   log.info("Registered mail id found successfully in table...");
	   }
	   else
	   {
		   Assert.assertTrue(false);
		   log.error("Registered mail id not found in table...");
	   }
	    
	}
	
	// User Search By First Name and Last Name
	
	@When("Enter customer first name")
	public void enter_customer_first_name() 
	{
	    scbn.enterFirstName("Fine");
	    log.info("User trying to search user by first name and added first name ");
	}

	@When("Enter customer last name")
	public void enter_customer_last_name() 
	{
	    scbn.enterLastName("joy");
	    log.info("User added last name");
	    
	    try 
		{
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}

	@Then("User should found by firstname and lastname in the search table")
	public void user_should_found_by_firstname_and_lastname_in_the_search_table()
	{
	    String expfullName = "Fine joy";
	    
	    boolean actfullName = scbn.searchByName(expfullName);
	    
	    if(actfullName == true) // true == true
	    {
	    	Assert.assertTrue(true);
	    	log.info("User found by first name and last name in result table successfully...");
	    }
	    else
	    {
	    	Assert.assertTrue(false);
	    	log.error("User not found by first name and last name in result table...");
	    }	    
	}
	
	// browser quitting method 
	//@After
	public void tearDown(Scenario sc) throws Throwable
	{
		System.out.println("Closing browser");
		//Screenshot code
		
		if(sc.isFailed()== true)
		{
			if (driver != null) 
			{
			    TakesScreenshot ts = (TakesScreenshot) driver;
			    File src = ts.getScreenshotAs(OutputType.FILE);
			    File trg = new File("./screenshots/Scr_1.png");
			    FileUtils.copyFile(src, trg);
			} 
			else 
			{
			  System.out.println("Driver is null, cannot take screenshot.");
			  log.error("Something Failed..pls try to indentify Error in Screenshot folder....");
		}	
		log.info("all browser closed...");
		driver.quit();
	}
  }

	@AfterStep // it will execute after each steps  
	public void addScreenshot(Scenario scenario) 
	{
		
		if (scenario.isFailed()) // if some steps fails then only it will execute
		{
			final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
		}
	}
	
}
