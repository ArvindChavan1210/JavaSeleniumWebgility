package meWebgPageFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.writeExcelData;

public class customersPage extends abstractClass {

	WebDriver driver;

	public customersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//td //a[contains(@href, '/customer')]")
	List<WebElement> store_customers;
	@FindBy(xpath = "(//table //tbody //tr[@class='Polaris-IndexTable__TableRow'])[1]")
	WebElement firstRow;

	public List<String> cust_lst(String sheetName) {
		try {
			System.out.println("Sheet Name Visible : "+sheetName);
			waitUntillElementVisible(firstRow); // Ensure table is visible
			List<String> allNames = store_customers.stream().map(e -> e.getText().strip()).collect(Collectors.toList());
			List<String> picked = new ArrayList<>();
			Random rand = new Random();
			for (int i = 0; i < 5; i++) {
				picked.add(allNames.get(rand.nextInt(allNames.size())));
			}
			Thread.sleep(1500);
			System.out.println(picked);
			writeExcelData.writeToFile("customerName", sheetName, "testData", picked);
			return picked;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
