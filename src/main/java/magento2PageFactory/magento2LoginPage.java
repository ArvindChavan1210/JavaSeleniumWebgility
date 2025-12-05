package magento2PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.readYaml;
import meWebgPageFactory.loginPage;

public class magento2LoginPage extends abstractClass {

	WebDriver driver;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);
	public static magento2DashboardPage dashboardPage;
	
	
	public magento2LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="username")
	WebElement logingField;
	@FindBy(id="login")
	WebElement passwordField;
	@FindBy(css = ".action-login")
	WebElement loginButton;
	
	public void loginMg2() {
		logger.info("Waiting for Login Modal Loading");
		waitUntillElementClickable(loginButton);
		logger.info("Entering User name as:"+" "+String.valueOf(readYaml.readData("magento2").get("username")));
		logingField.sendKeys(String.valueOf(readYaml.readData("magento2").get("username")));
		logger.info("Entering password as:"+ String.valueOf(readYaml.readData("magento2").get("password")));
		passwordField.sendKeys(String.valueOf(readYaml.readData("magento2").get("password")));
		logger.info("Click on Login Button");
		loginButton.click();
		try{
			Thread.sleep(500);
		}catch(Exception e) {
			logger.error(e.getMessage(),e);
		}
		dashboardPage=new magento2DashboardPage(driver);
	}
	
}
