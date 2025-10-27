package stepdefinition;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.*;
import org.openqa.selenium.WebDriver;

import pageobjects.AddNewCustomer;
import pageobjects.LoginPage;
import pageobjects.SearchCustomerByEmail;
import pageobjects.SearchCustomerByName;
import utilities.ReadConfig;

public class BaseClass 
{
	//here we store all common class name , methods
	
	static WebDriver driver;
	LoginPage lp;
    AddNewCustomer anc;
	SearchCustomerByEmail scbe;
	SearchCustomerByName scbn;
	static Logger log;
	ReadConfig rc;
	
	//generate random email address 
	public String creatingEmailId()
	{
		return RandomStringUtils.randomAlphabetic(5);
	}

}
