package Org.SeleniumJava.ShopifyMewebg;

import java.util.List;
import org.testng.annotations.*;
import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readExcel;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.dashboardPage;
import meWebgPageFactory.loginPage;

public class createPaidOrders extends baseClass {

	loginPage loginPage;
	String storeName;

	@BeforeClass
	@Parameters("store")
	public void setUp(String store) {
		this.storeName = store;
		driver.get(readYaml.readData(storeName).get("url").toString());
		loginPage = new loginPage(driver, storeName);
		loginPage.login();
		meWebgPageFactory.loginPage.dashboardPage.navElements("Customers");
		dashboardPage.customersPage.cust_lst(storeName + "-paid");
		if (storeName.equalsIgnoreCase("Gilli")) {
			meWebgPageFactory.loginPage.dashboardPage.navElements("Products");
			dashboardPage.productsPage.prod_list(storeName + "-paid");
		}

	}

	@Test(priority = 1, dataProvider = "orderDataforPaidOrders", invocationCount = 1)
	public void createPaidOrder(String customerName, String productName, String paymentMethod) {

		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
		dashboardPage.ordersPage.createOrder();
		dashboardPage.ordersPage.addProducts(productName, "All");
		dashboardPage.ordersPage.addShipping();
		dashboardPage.ordersPage.productquantity();
//		dashboardPage.ordersPage.addDiscount("Percentage", "10");
		dashboardPage.ordersPage.addCustomer(customerName);
		dashboardPage.ordersPage.createPaidOrder("Mark as Paid", paymentMethod);
		meWebgPageFactory.loginPage.dashboardPage.navElements("Orders");
	}

	@DataProvider(name = "orderDataforPaidOrders")
	public Object[][] orderDataforPaidOrders() {
		List<String> customerNames = readExcel.getSpecificColumnData("customerName", storeName + "-paid", "testData");
		List<String> skus = readExcel.getSpecificColumnData("productName", storeName + "-paid", "testData");
		List<String> paymentMethods = readExcel.getSpecificColumnData("paymentMethodName", storeName + "-paid",
				"testData");

		int size = Math.min(customerNames.size(), Math.min(skus.size(), paymentMethods.size()));
		Object[][] inputdata = new Object[size][3];

		for (int i = 0; i < size; i++) {
			inputdata[i][0] = customerNames.get(i);
			inputdata[i][1] = skus.get(i);
			inputdata[i][2] = paymentMethods.get(i);
		}
		return inputdata;
	}
}
