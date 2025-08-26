package pageObjects;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utilities.waitHelper;

public class saleSummaryScreen extends waitHelper {

	AndroidDriver driver;

	public saleSummaryScreen(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvTitle")
	private WebElement saleSummaryTitle;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/buttonBack")
	private WebElement backBtn;

	@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id=\"com.apprication.quickveemanager.dev:id/text_input_end_icon\"])")
	private WebElement dateIcon;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tietStartDate")
	private WebElement startDate;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tietEndDate")
	private WebElement endDate;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/btnSearch")
	private WebElement searchBtn;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/ivSearchLogo")
	private WebElement searchLogo;

	@AndroidFindBy(id = "com.apprication.quickveemanager.dev:id/tvSearchDataMessage")
	private WebElement searchText;

	@AndroidFindBy(id = "android:id/date_picker_header_year")
	private WebElement dateHeaderYear;

	@AndroidFindBy(id = "android:id/date_picker_header_date")
	private WebElement dateHeaderMonth;

	@AndroidFindBy(id = "android:id/month_view")
	private WebElement monthView;

	@AndroidFindBy(id = "android:id/button1")
	private WebElement OkBtn;

	@AndroidFindBy(id = "android:id/button2")
	private WebElement cancelBtn;

	@AndroidFindBy(id = "android:id/prev")
	private WebElement previousMonth;

//	@AndroidFindBy(xpath = "//android.view.View[@content-desc=\"25 August 2025\"]")
//	private WebElement currectDate;

	public boolean saleSummaryDisplay() {
		return saleSummaryTitle.isDisplayed();
	}

	public String saleSummaryText() {
		return saleSummaryTitle.getText();
	}

	public boolean backBtnDisplay() {
		return backBtn.isDisplayed();
	}

	public void backBtnClick() {
		backBtn.click();
	}

	public boolean dateIcon() {
		return dateIcon.isDisplayed();
	}

	public String startDateText() {
		return startDate.getText();
	}

	public void startDateClick() {
		startDate.click();
	}

	public String endDateText() {
		return endDate.getText();
	}

	public boolean dateHeaderYearDisplay() {
		return dateHeaderYear.isDisplayed();
	}

	public String dateHeaderYearText() {
		return dateHeaderYear.getText();
	}

	public boolean dateHeaderMonthDisplay() {
		return dateHeaderMonth.isDisplayed();
	}

	public String dateHeaderMonthText() {
		return dateHeaderMonth.getText();
	}

	public boolean monthViewDisplay() {
		return monthView.isDisplayed();
	}

	public boolean selectedDate() {
		LocalDate today = LocalDate.now();

		// Format as "d MMMM yyyy" → e.g., "25 August 2025"
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy");
		String formattedDate = today.format(formatter);

		String xpath = "//android.view.View[@content-desc='" + formattedDate + "']";

		WebElement dateElement = driver.findElement(By.xpath(xpath));
		// return dateElement.isSelected();
		return dateElement.isSelected();
	}

	public boolean clickFutureDate() {
		LocalDate today = LocalDate.now();
	    LocalDate future = today.plusDays(1);

		// Format as "d MMMM yyyy" → e.g., "25 August 2025"
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy");
	    String futureDate = future.format(formatter);

		String xpath = "//android.view.View[@content-desc='" + futureDate + "']";

		WebElement dateElement = driver.findElement(By.xpath(xpath));
		// return dateElement.isSelected();
		return dateElement.isEnabled();
	}


//		public void validateCurrentDateSelection() {
//	    Assert.assertTrue(currectDate.isDisplayed(), "Current date is not highlighted!");
//	}

	public void validatePreviousMonthNavigation() {
		String beforeMonth = dateHeaderMonth.getText();
		previousMonth.click();
		String afterMonth = dateHeaderMonth.getText();

		Assert.assertNotEquals(beforeMonth, afterMonth, "Month did not change after clicking previous!");
	}

	public void validateDateSelection() {
		WebElement dateToSelect = driver
				.findElement(AppiumBy.xpath("//android.view.View[@content-desc=\"15 August 2025\"]"));
		dateToSelect.click();

		String selectedDate = dateToSelect.getAttribute("selected");
		Assert.assertEquals(selectedDate, "true", "Date not selected properly!");
	}

	public void validateOkAndCancelButtons() {
		// Select a date
		WebElement dateToSelect = driver
				.findElement(AppiumBy.xpath("//android.view.View[@content-desc=\"20 August 2025\"]"));
		dateToSelect.click();

		OkBtn.click();

		WebElement selectedDateField = driver.findElement(AppiumBy.id("com.example:id/selectedDateText"));
		Assert.assertTrue(selectedDateField.getText().contains("20"), "OK did not confirm date!");

		startDate.click();
		cancelBtn.click();
		Assert.assertFalse(monthView.isDisplayed(), "Cancel button did not dismiss the calendar!");
	}

}
