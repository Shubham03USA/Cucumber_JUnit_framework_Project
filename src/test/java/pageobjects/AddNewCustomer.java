package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddNewCustomer 
{
	WebDriver ldriver;

	public AddNewCustomer(WebDriver rdriver) 
	{
		this.ldriver = rdriver;
		PageFactory.initElements(ldriver, this);
	}
	
	@FindBy(xpath = "//a[@href='#']//p[contains(text(),'Customers')]")WebElement lnk_customers_menu;
	
	@FindBy(xpath = "//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]")WebElement lnk_customers_opt;
	
	@FindBy(xpath = "//div[@class='float-right']//a[@class='btn btn-primary']")WebElement add_new_btn;
	
	@FindBy(xpath = "//input[@id='Email']")WebElement emailbx; 
	
	@FindBy(xpath = "//input[@id='Password']")WebElement passwordbx;
	
	@FindBy(xpath = "//input[@id='FirstName']")WebElement firstnamebx;
	
	@FindBy(xpath = "//input[@id='LastName']")WebElement lastnamebx;
	
	@FindBy(xpath = "//input[@id='Gender_Male']")WebElement male;
	@FindBy(xpath = "//input[@id='Gender_Female']")WebElement female;
	
	@FindBy(xpath = "//input[@id='Company']")WebElement companynamebx;
	
	@FindBy(xpath = "//input[@id='IsTaxExempt']")WebElement is_tax_exempt;
/*	
	@FindBy(xpath = "")WebElement newsletterbx;
	@FindBy(xpath = "//li[@role='option']")WebElement newsletterdrp;
	span[@class='select2-container select2-container--default select2-container--open']//li
		
	@FindBy(xpath = "//span[@class='select2-selection__choice__remove']")WebElement removeOption;
	@FindBy(xpath = "//div[@class='input-group-append input-group-required']")WebElement customer_roles;	
	@FindBy(xpath = "//span[@class='select2-dropdown select2-blue select2-dropdown--below']//li") List<WebElement>customer_roles_options; 

	@FindBy(xpath = "//li[normalize-space()='Administrators']")WebElement admistratiors_opt;
	@FindBy(xpath = "//li[normalize-space()='Forum Moderators']")WebElement Forum_Moderators_opt;
	@FindBy(xpath = "//li[normalize-space()='Registered']")WebElement Registered_opt;
	@FindBy(xpath = "//li[normalize-space()='Guests']")WebElement Guests_opt;
	@FindBy(xpath = "//li[contains(text(),'Vendors')]")WebElement Vendors_opt;
*/	
	@FindBy(xpath = "//select[@id='VendorId']")WebElement manager_of_vendor;
		
	@FindBy(xpath = "//input[@id='Active']")WebElement active;
	
	@FindBy(xpath = "//input[@id='MustChangePassword']")WebElement mustchange_password;
	
	@FindBy(xpath = "//textarea[@id='AdminComment']")WebElement admincommentbx;
	
	@FindBy(xpath = "//button[@name='save']")WebElement save_btn;
	
	// Action Methods
	
	public String getPageTitle()
	{
		return ldriver.getTitle();	
	}
	
	public void clickOnCustomerMenu()
	{
		lnk_customers_menu.click();
	}
	
	public void clickOnCustomerOptionMenu()
	{
		lnk_customers_opt.click();
	}

	public void clickOnAddNewBtn()
	{
		add_new_btn.click();
	}
	
	public void enterEmailaddress(String mail)
	{
		emailbx.sendKeys(mail);
	}
	
	public void enterPassword(String pass)
	{
		passwordbx.sendKeys(pass);
	}
	
	public void enterFirstName(String fname)
	{
		firstnamebx.sendKeys(fname);
	}
	
	public void enterlastName(String lname)
	{
		lastnamebx.sendKeys(lname);
	}
	
	public void enterSelectGender(String gender)
	{
		if(gender.equals("Male"))
		{
			male.click();
		}
		else if(gender.equals("Female"))
		{
			female.click();
		}
		else
		{
			male.click();
		}
	}
	
	public void enterComapanyName(String Cmpname)
	{
		companynamebx.sendKeys(Cmpname);
	}
	
	public boolean selecttaxbox()
	{
		if(is_tax_exempt.isSelected())
		{
			 System.out.println("Already Selected tax box");
		}
		else
		{
			is_tax_exempt.click();
		}
		return true;
	}
/*	
	public void selectNewsLetter()
	{
		newsletterbx.sendKeys("nopCommerce admin demo store");
		
	}
	
	public void selectCustomerRole(String value)
	{
		
		//customer_roles.clear();
		
		WebDriverWait w = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		w.until(ExpectedConditions.elementToBeClickable(customer_roles));
		
		customer_roles.click();
		removeOption.click();
		
		for (WebElement ele : customer_roles_options) 
		{
			String opt = ele.getText();
			System.out.println("Options"+opt);
			if(opt.equalsIgnoreCase(value))
			{
				ele.click();
			}			
		}
		
	}
*/
	
	public void selectVendorOption(String value)
	{
		Select drp=new Select(manager_of_vendor);
		drp.selectByVisibleText(value);
		
	}
	
	public boolean selectActive(boolean b)
	{
		return active.isSelected();
	}
	
	public void selectChangePassword()
	{
		mustchange_password.click();
	}
	
	public void enterAdminComment(String text)
	{
		admincommentbx.sendKeys(text);
	}
	
	public void saveCustomerForm()
	{
		save_btn.click();
	}
	
}
