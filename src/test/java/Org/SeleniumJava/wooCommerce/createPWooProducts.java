package Org.SeleniumJava.wooCommerce;

import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import wooCommercePageFactory.wooLoginPage;

public class createPWooProducts extends baseClass {

	@Test
	public void createProduct() {
		wooLoginPage wooLogin = new wooLoginPage(driver);
		wooLogin.login();
		wooLogin.dashboardPage.clickRequriedDashboardElement("WooCommerce", "Products");
		for (int i = 0; i < 3; i++) {
			wooLoginPage.dashboardPage.wooProductspage.addRandomProduct();
		}
	}

}
