package wooCommercePageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.loginPage;

public class wooLoginPage extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);
	public static wooDashboardPage dashboardPage;

	public wooLoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user_login")
	WebElement username;
	@FindBy(id = "user_pass")
	WebElement password;
	@FindBy(id = "wp-submit")
	WebElement loginButton;
	@FindBy(id = "adminmenuwrap")
	WebElement dashBoardLocator;
	@FindBy(linkText = "Remind me later")
	WebElement remindMeLaterLink;

	public void login() {
		try {
			logger.info("WooCommece Store Login Starts");
			driver.get(String.valueOf(readYaml.readData("woocommerce1").get("url")));
			logger.info("Wait for visiblity of Login Button");
			waitUntillElementVisible(loginButton);
			logger.info("Login Button visible, entering user name");
			username.sendKeys(String.valueOf(readYaml.readData("woocommerce1").get("username")));
			logger.info("user name enterned, entering password");
			password.sendKeys(String.valueOf(readYaml.readData("woocommerce1").get("password")));
			logger.info("password entered, clicking on login Button");
			loginButton.click();
			logger.info("login Button clicked waiting for dashboard element");
			waitUntillElementVisible(dashBoardLocator);
			if (!dashBoardLocator.isDisplayed()) {
				waitUntillElementClickable(remindMeLaterLink);
				remindMeLaterLink.click();
			}
			assert dashBoardLocator.isDisplayed();
			logger.info("userlanded on dashboard page");
			dashboardPage=new wooDashboardPage(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
