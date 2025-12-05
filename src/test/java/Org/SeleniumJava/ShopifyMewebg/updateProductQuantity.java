package Org.SeleniumJava.ShopifyMewebg;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class updateProductQuantity extends baseClass {
	
	loginPage loginPage;
	String storeName;
	
	@BeforeClass
	@Parameters("store")
	public void setUp(String store) {
		this.storeName = store;
		driver.get(readYaml.readData(storeName).get("url").toString());
		loginPage = new loginPage(driver, storeName);
		loginPage.login();
//		meWebgPageFactory.loginPage.dashboardPage.navElements("Customers");
//		dashboardPage.customersPage.cust_lst(storeName + "-paid");
//		if (storeName.equalsIgnoreCase("Gilli")) {
//			meWebgPageFactory.loginPage.dashboardPage.navElements("Products");
//			dashboardPage.productsPage.prod_list(storeName + "-paid");
//		}

	}
	
	@Test
	public void updateStoreProduct() {
		meWebgPageFactory.loginPage.dashboardPage.navElements("Products");
		dashboardPage.productsPage.getProducts(storeName + "-paid");
		dashboardPage.productsPage.updateProduct();
	}

}
