package Org.SeleniumJava.BigCommerce;

import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readExcel;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class GetCustomersfromShopify extends baseClass {


		loginPage loginPage;

	@Test
	public void loginToShopify() {
		driver.get("https://admin.shopify.com/store/mewebg");
//		loginPage = new loginPage(driver, "mewebg"); // Reuse the class-level variable
//		loginPage.login();
//		meWebgPageFactory.loginPage.dashboardPage.navElements("Customers");
//		dashboardPage.customersPage.cust_lst("partiallypaid");
//		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
//		dashboardPage.ordersPage.createOrder();
//		dashboardPage.ordersPage.addProducts("Plastic_card", "SKU");
//		dashboardPage.ordersPage.addCustomer(readExcel.getSpecificColumnData("customerName", "partiallypaid", "testData").get(0));
////		dashboardPage.ordersPage.createPaidOrder("Mark as Paid", paymentOption);
	}

}
