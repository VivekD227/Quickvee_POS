package testCases;

import org.testng.annotations.BeforeMethod;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.*;

import pageObjects.homeScreen;
import pageObjects.lockPinScreen;
import pageObjects.saleSummaryScreen;
import utilities.BaseClass;

public class testCases_SalesSummary extends BaseClass {

	saleSummaryScreen salesummary;
	homeScreen homescreen;
	lockPinScreen lockscreen;

	@BeforeMethod
	public void init() {

		homescreen = new homeScreen(driver);
		salesummary = new saleSummaryScreen(driver);
		lockscreen = new lockPinScreen(driver);

	}

	@Test(priority = 1)
	public void CheckUI() {

		lockscreen.enterPasscode("1111");
		Assert.assertTrue(homescreen.storeNameDisplay(), "Not in a home page");

		homescreen.menuBtnClick();
		homescreen.menuSaleSummaryBtnClick();

		Assert.assertTrue(salesummary.saleSummaryDisplay(), "Sale summary title not displayed");
		String sale = "Sales Summary";
		Assert.assertEquals(salesummary.saleSummaryText(), sale, "Sales Summary value mix match");

		Assert.assertTrue(salesummary.backBtnDisplay(), "Back button not displayed");
		Assert.assertTrue(salesummary.dateIcon(), "Date Icon not displayed");

		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formattedDate = today.format(formatter);

		Assert.assertEquals(salesummary.startDateText(), formattedDate, "End Date Mix match");
		Assert.assertEquals(salesummary.endDateText(), formattedDate, "End Date Mix match");
		Assert.assertEquals(salesummary.endDateText(), salesummary.startDateText(),
				"Start Date is not equal to end date");

	}

	@Test(priority = 2)
	public void startDateValidation() {

		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formattedDate = today.format(formatter);

		salesummary.startDateClick();

		Assert.assertTrue(salesummary.dateHeaderYearDisplay(), "Year is not displayed");
		int year = LocalDate.now().getYear();

		Assert.assertEquals(salesummary.dateHeaderYearText(), String.valueOf(year), "Current year mix match");

		Assert.assertFalse(salesummary.clickFutureDate(), "Future date is enable");
		Assert.assertFalse(salesummary.futureDateClickAble(), "Future date is clickable");

		salesummary.validatePreviousMonthNavigation();
		salesummary.OkBtnClick();

		Assert.assertNotEquals(salesummary.startDateText(), formattedDate);

		salesummary.backBtnClick();
		homescreen.menuBtnClick();
		homescreen.menuSaleSummaryBtnClick();
		
		salesummary.validateOkAndCancelButtons();
		Assert.assertEquals(salesummary.startDateText(), formattedDate);

	}
	
	@Test(priority = 3)
	public void endDateValidation() {
		
		salesummary.endDateClick();
	
		Assert.assertTrue(salesummary.dateHeaderYearDisplay(), "Year is not displayed");
		int year = LocalDate.now().getYear();
		
		Assert.assertEquals(salesummary.dateHeaderYearText(), String.valueOf(year), "Current year mix match");

		Assert.assertFalse(salesummary.clickFutureDate(), "Future date is enable");
		Assert.assertFalse(salesummary.futureDateClickAble(), "Future date is clickable");

	}
	
}
