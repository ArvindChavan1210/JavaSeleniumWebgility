package Org.SeleniumJava.Magento2;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readYaml;
import magento2PageFactory.magento2LoginPage;

public class magento2RandomOrder extends baseClass {
	
	@Test
	public void createRandomMagento2Order() {
		driver.get(String.valueOf(readYaml.readData("magento2").get("url")));
		magento2LoginPage login=new magento2LoginPage(driver);
		login.loginMg2();
		login.dashboardPage.selectDashboardElement("sales", "orders");
		List<String> list_of_customers = Arrays.asList("michael.brown@example.com", "emily.davis@example.com",
				"robert.wilson@example.com", "sarah.johnson@example.com");
		Random random = new Random();
		String selectedCustomer = list_of_customers.get(random.nextInt(list_of_customers.size()));
		login.dashboardPage.ordersPage.randomOrder(selectedCustomer,1);
	}

}
