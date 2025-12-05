package Org.SeleniumJava;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class PropertiesReaders {

	public static String readProperty(String name_of_field, String filePath) {
		try {

			Properties pr = new Properties();
			pr.load(new FileReader(new File(filePath)));
			String req_property = pr.getProperty(name_of_field);
			return req_property;

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return null;
	}

	
	public static void main(String[] args) {
		System.out.println(readProperty("username","..\\SeleniumJava\\src\\test\\java\\Org\\SeleniumJava\\ShopifyMewebg\\shopifCredentials.properties"));
	}
}
