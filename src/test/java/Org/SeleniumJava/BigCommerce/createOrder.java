package Org.SeleniumJava.BigCommerce;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.Cookie;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Org.SeleniumJava.baseClass;
import Org.SeleniumJava.readYaml;
import bigCommercePageFactory.loginPageBigCommerce;

public class createOrder extends baseClass {
	
	
	loginPageBigCommerce loginPageBigCommerce;
	
	@BeforeClass
	public void setup() throws IOException {
	    driver.get(readYaml.readData("bigcommerce").get("url").toString());
	    loginPageBigCommerce = new loginPageBigCommerce(driver);

	    // Load cookies from file
	    File file = new File("bigcommerce_cookies.data");
	    if (file.exists()) {
	        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
	        String line;

	        while ((line = bufferedReader.readLine()) != null) {
	            String[] token = line.split(";");
	            String name = token[0];
	            String value = token[1];
	            String domain = token[2];
	            String path = token[3];
	            Date expiry = null;

	            if (!token[4].equals("null")) {
	                expiry = new Date(token[4]);
	            }

	            boolean isSecure = Boolean.parseBoolean(token[5]);
	            Cookie cookie = new Cookie(name, value, domain, path, expiry, isSecure);
	            driver.manage().addCookie(cookie);
	        }

	        bufferedReader.close();
	        driver.navigate().refresh(); // Important: refresh after adding cookies
	    } else {
	        System.out.println("Cookie file not found. Please run manual login and save cookies first.");
	    }
	}

	@Test
	public void proceedOrder() {
		loginPageBigCommerce.loginToBigComm();
		
	}
}
