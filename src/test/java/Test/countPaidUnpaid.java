package Test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class countPaidUnpaid extends baseClass {
	loginPage loginPage;
	String storeName;

	@BeforeClass
	public void setUp() {
		driver.get(readYaml.readData("mewebg").get("url").toString());
		loginPage = new loginPage(driver, "mewebg");
		loginPage.login();
	}

	@Test
	public void getCount() {
		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
		dashboardPage.ordersPage.getFlagCount();
	
	}

	
	
}
