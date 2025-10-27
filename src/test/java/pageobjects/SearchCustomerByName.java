package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchCustomerByName
{
    WebDriver ldriver;
	
	public SearchCustomerByName(WebDriver rdriver)
	{
		this.ldriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}


	@FindBy(xpath = "//input[@id='SearchFirstName']")WebElement firstName;
	@FindBy(xpath = "//input[@id='SearchLastName']")WebElement lastName;
	@FindBy(xpath = "//button[@id='search-customers']")WebElement searchBtn;
	@FindBy(xpath = "//table[@id='customers-grid']//tbody//tr")List<WebElement> totalRow;

	
	public void enterFirstName(String fname)
	{
		firstName.sendKeys(fname);
	}
	
	public void enterLastName(String lname)
	{
		lastName.sendKeys(lname);
	}
	
	public void clickOnSearchBtn()
	{
		searchBtn.click();
	}
	
	// Another way to find specific data from table
	public boolean searchByName(String name)
	{
		boolean found= false;
		 
		 int rowCount = totalRow.size();
		 
		 for(int r=1;r<=rowCount;r++)
		 {
			  WebElement eleName = ldriver.findElement(By.xpath("//table[@id='customers-grid']//tbody//tr["+ r +"]//td[3]"));
			  
			  String actName = eleName.getText();
			  
			  if(actName.equalsIgnoreCase(name))
			  {
				  found = true;
				  break;
			  }
		 }
		return found;
	}

}
