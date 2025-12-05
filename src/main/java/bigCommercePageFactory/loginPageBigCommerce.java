package bigCommercePageFactory;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.readYaml;

public class loginPageBigCommerce extends abstractClass {
	WebDriver driver;

	private static final Logger logger = LoggerFactory.getLogger(loginPageBigCommerce.class);

	public loginPageBigCommerce(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user_email")
	WebElement loginEmail;
	@FindBy(id = "user_password")
	WebElement loginPassword;
	@FindBy(id = "login_submit_button")
	static WebElement loginButton;

	public void loginToBigComm() {
		try {

			logger.info("<<--User on Login Page -->>");
			logger.info("Wait Untill loading of all elements");
			waitUntillElementClickable(loginButton);
			logger.info("Entering username");
			loginEmail.sendKeys(readYaml.readData("bigcommerce").get("username").toString());
			logger.info("Entering password");
			loginPassword.sendKeys(readYaml.readData("bigcommerce").get("password").toString());
			logger.info("Validating on Login Button is displayed");
			assert loginButton.isDisplayed();
			logger.info("Login Button is displayed, hence clicking on login button");
			loginButton.click();
			System.out.println("Please login manually and enter OTP if prompted...");
		    Thread.sleep(60000); // Wait for manual login & OTP (adjust as needed)
		    File file = new File("bigcommerce_cookies.data");
		    if (!file.exists()) file.createNewFile();
		    FileWriter writer = new FileWriter(file);
		    BufferedWriter bufferedWriter = new BufferedWriter(writer);

		    for (Cookie ck : driver.manage().getCookies()) {
		        bufferedWriter.write((ck.getName() + ";" + ck.getValue() + ";" + ck.getDomain() + ";" +
		                ck.getPath() + ";" + ck.getExpiry() + ";" + ck.isSecure()));
		        bufferedWriter.newLine();
		    }

		    bufferedWriter.close();

		} catch (Exception e) {
			logger.info(e.getMessage());
			logger.error("Failed on Login page", e);

		}
	}

}
