package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver ldriver;
	
	public LoginPage(WebDriver rdriver)
	{
		this.ldriver = rdriver;
		PageFactory.initElements(rdriver,this);		
	}
	
	@FindBy(xpath = "//input[@id='Email']") WebElement emailbx;
	@FindBy(xpath = "//input[@id='Password']") WebElement passbx;
	@FindBy(xpath = "//button[@type='submit']") WebElement loginbtn;
	@FindBy(xpath = "//a[contains(text(),'Logout')]") WebElement logoutbtn;
	
	
	public void enterEmail(String emailid)
	{
		emailbx.clear();
		emailbx.sendKeys(emailid);
	}
	
	public void enterPass(String pass)
	{
		passbx.clear();
		passbx.sendKeys(pass);
	}
	
	public void clickloginbtn()
	{
		loginbtn.click();
	}
	
	public void clicklogoutbtn()
	{
		logoutbtn.click();
	}
	

}
