package Org.SeleniumJava.ShopifyMewebg;

import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readExcel;
import meWebgPageFactory.customersPage;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class createUnpaidOrders extends baseClass {

	loginPage loginPage;
	List<String> customers;
	customersPage customersPage;
	

	@Test(priority=1, retryAnalyzer = Org.SeleniumJava.RetryAnalyzer.class) 
	public void loginToShopify(){
		driver.get("https://admin.shopify.com/store/mewebg");
	    loginPage = new loginPage(driver,"mewebg"); // Reuse the class-level variable
	    loginPage.login();
		//meWebgPageFactory.loginPage.dashboardPage.navElements("Products");
//		dashboardPage.productsPage.prod_list("unpaid");
	    meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
	    
	}

	@Test(priority = 4, dataProvider = "voidData", dependsOnMethods = "loginToShopify", invocationCount = 1)
	public void UnpaidOrders(String customerName, String productName, String paymentTerm) {
		dashboardPage.unpiadOrders .createOrder();
		dashboardPage.unpiadOrders.addProducts(productName, "All");
		dashboardPage.ordersPage.addShipping();
		dashboardPage.unpiadOrders.unpaidOrderWithTerms(customerName,paymentTerm);
		
		
		
		
	}

	@DataProvider
	public Object[][] voidData() {

		List<String> customerNames = readExcel.getSpecificColumnData("customerName", "unpaid","testData");
		List<String> skus = readExcel.getSpecificColumnData("productName", "unpaid","testData");
		List<String> paymentTerms = readExcel.getSpecificColumnData("paymentTerm", "unpaid","testData");

		System.out.println("Customer Names: " + customerNames);
		System.out.println("SKUs: " + skus);
		System.out.println("Payment Terms: " + paymentTerms);

		int size = Math.min(customerNames.size(), Math.min(skus.size(), paymentTerms.size()));
		Object[][] inputdata = new Object[size][3];

		for (int i = 0; i < size; i++) {
			inputdata[i][0] = customerNames.get(i);
			inputdata[i][1] = skus.get(i);
			inputdata[i][2] = paymentTerms.get(i);
		}
		return inputdata;
	}

}