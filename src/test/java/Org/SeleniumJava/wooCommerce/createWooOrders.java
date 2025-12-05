package Org.SeleniumJava.wooCommerce;

import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import wooCommercePageFactory.wooDashboardPage;
import wooCommercePageFactory.wooLoginPage;

public class createWooOrders extends baseClass {

	@Test
	public void wooOrders() {
		
		wooLoginPage wooLogin = new wooLoginPage(driver);
		wooLogin.login();
		int j=0;
		
		for (int i = 0; i < 2; i++) {
			
			wooLoginPage.dashboardPage.clickRequriedDashboardElement("WooCommerce", "Orders");
			wooDashboardPage.wooOrderCreation.addCustomer();
			wooDashboardPage.wooOrderCreation.addRandomItems(1, "Add product(s)");
			
			j++;
		}
		System.out.println("Number of Orders created :"+j);

	}

}
