package pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchCustomerByEmail 
{
	WebDriver ldriver;
	
	public SearchCustomerByEmail(WebDriver rdriver)
	{
		this.ldriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	@FindBy(xpath = "//input[@id='SearchEmail']")WebElement emailBox;
	@FindBy(xpath = "//button[@id='search-customers']")WebElement searchBtn;
	
	//@FindBy(xpath = "//div[@id='customers-grid_wrapper']")WebElement searchResultTable; 
	//@FindBy(xpath = "//div[@id='customers-grid_wrapper']//tbody//tr")List<WebElement> totalRows;
	
	@FindBy(xpath = "//div[@id='customers-grid_wrapper']//tbody//tr//td")List<WebElement> totalRowData;
	
	public void enterEmailadd(String mail)
	{
		emailBox.sendKeys(mail);
	}
	
	public void clickOnSearchBtn()
	{
		searchBtn.click();
	}
	
	// this one way 
	public boolean validateSearchEmail(String email)
	{
		for (WebElement ele : totalRowData) 
		{
			String txt = ele.getText();
						
			if(txt.equalsIgnoreCase(email))
			{
				return true;
			}
		}
		return false;
	}

}
