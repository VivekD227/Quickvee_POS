package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utilities.waitHelper;

public class saleSummyCalculation extends waitHelper{

	AndroidDriver driver;

	public saleSummyCalculation(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvGrossSalesTitle")
	private WebElement grossSaleTitle;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvGrossSalesAmount")
	private WebElement grossSaleAmount;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvLoyaltyPoints")
	private WebElement loyaltyPointTitle;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvLoyaltyPointsAmount")
	private WebElement loyaltyPointAmount;
	
	@AndroidFindBy(id= "com.apprication.quickveemanager.dev:id/tvDiscounts")
	private WebElement discountTitle;
	
	@AndroidFindBy(id= "com.apprication.quickveemanager.dev:id/tvDiscountsAmount")
	private WebElement discountAmount;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvRefunds")
	private WebElement refundsTitle;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvRefundsAmount")
	private WebElement refundsAmount;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvStoreCreditRefunds")
	private WebElement storeCreditTitle;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvStoreCreditRefundsAmount")
	private WebElement storeCredentAmount;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvStoreCreditRefundsAmount")
	private WebElement netSalesTitle;
	
	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvNetSalesAmount")
	private WebElement netSalesAmount;
	
	public String getGrossSaleTitle() {
		return grossSaleTitle.getText();
	}
	
	public boolean grossSaleTitleDisplay() {
		return grossSaleTitle.isDisplayed();
	}
}
