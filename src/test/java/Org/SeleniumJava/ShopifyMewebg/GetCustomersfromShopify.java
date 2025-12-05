package Org.SeleniumJava.ShopifyMewebg;

import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readYaml;
import bigCommercePageFactory.loginPageBigCommerce;

public class GetCustomersfromShopify extends baseClass {


		loginPageBigCommerce loginPageBigCommerce;

	@Test
	public void loginToShopify() {
		driver.get(readYaml.readData("bigcommerce").get("url").toString());
		loginPageBigCommerce=new loginPageBigCommerce(driver);
		loginPageBigCommerce.loginToBigComm();
	
	}

}
