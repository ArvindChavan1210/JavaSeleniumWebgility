package Org.SeleniumJava.ShopifyMewebg;

import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readExcel;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class createPartiallyPaidOrders extends baseClass {

	loginPage loginPage;

	@Test(priority = 1, retryAnalyzer = Org.SeleniumJava.RetryAnalyzer.class)
	public void loginToShopify() {
		driver.get(readYaml.readData("mewebg").get("url").toString());
		loginPage = new loginPage(driver, "mewebg"); // Reuse the class-level variable
		loginPage.login();
		meWebgPageFactory.loginPage.dashboardPage.navElements("Customers");
		dashboardPage.customersPage.cust_lst("partiallypaid");
	}

	@Test(dependsOnMethods = "loginToShopify", dataProvider = "datapartial", invocationCount = 2)
	public void partiallPaidOrders(String firstProduct, String customerName, String paymentOption,
			String secondProduct) {
		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
		dashboardPage.ordersPage.createOrder();
		dashboardPage.ordersPage.addProducts(firstProduct.strip(), "All");
		dashboardPage.ordersPage.addCustomer(customerName);
		dashboardPage.ordersPage.addShipping();
		dashboardPage.ordersPage.createPaidOrder("Mark as Paid", paymentOption);
		dashboardPage.ordersPage.clickEditOrder();
		dashboardPage.ordersPage.addSecondProduct(secondProduct.strip(), "All");
		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");

	}

	@DataProvider
	public Object[][] datapartial() {

		List<String> firstProduct = readExcel.getSpecificColumnData("productName", "partiallypaid", "testData");
		List<String> customerName = readExcel.getSpecificColumnData("customerName", "partiallypaid", "testData");
		List<String> paymentMethod = readExcel.getSpecificColumnData("paymentMethodName", "partiallypaid", "testData");
		List<String> secondProduct = readExcel.getSpecificColumnData("secondproductName", "partiallypaid", "testData");

		int size = Math.min(customerName.size(), Math.min(firstProduct.size(), paymentMethod.size()));
		Object[][] inputdata = new Object[size][4];

		for (int i = 0; i < size; i++) {
			inputdata[i][0] = firstProduct.get(i); // firstProduct
			inputdata[i][1] = customerName.get(i); // customerName
			inputdata[i][2] = paymentMethod.get(i); // paymentOption
			inputdata[i][3] = secondProduct.get(i); // secondProduct
		}

		return inputdata;
	}
}
