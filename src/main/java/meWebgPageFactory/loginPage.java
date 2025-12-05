package meWebgPageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Org.SeleniumJava.abstractClass;
import Org.SeleniumJava.readYaml;

public class loginPage extends abstractClass {

	WebDriver driver;
	String storeName;
	public static dashboardPage dashboardPage;
	private static final Logger logger = LoggerFactory.getLogger(loginPage.class);

	
	public loginPage(WebDriver driver, String storename) {
		super(driver);
		this.driver = driver;
		this.storeName=storename;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".main-content .login-card")
	WebElement homePageLocator;
	@FindBy(id = "account_email")
	WebElement userEmail;
	@FindBy(css = ".login-button")
	WebElement loginButton;
	@FindBy(id = "account_password")
	WebElement userPassword;
	@FindBy(css = ".footer-form-submit .captcha__submit")
	WebElement mainLoginButton;
	@FindBy(xpath = "//div[@class='captcha-element captcha-error captcha--loading-failed']")
	WebElement captchaWarningPopup;
	@FindBy(xpath = "//div[@id='h-captcha'] //iframe")
	WebElement iframeofCaptcha;
	@FindBy(xpath = "//div[@id='checkbox']")
	WebElement captchaCheckBox;

	public void login() {
		try {
			logger.info("Login process started.");
			waitUntillElementVisible(homePageLocator);
			assert homePageLocator.isDisplayed();
			userEmail.sendKeys(readYaml.readData(storeName).get("username").toString());
			waitUntillElementClickable(loginButton);
			assert loginButton.isEnabled();
			loginButton.click();
			logger.info("Clicked continue/login button.");
			Thread.sleep(1000);
			try {
				if (iframeofCaptcha.isDisplayed()) {
					driver.switchTo().frame(iframeofCaptcha); // ✅ Correct iframe element
					waitUntillElementClickable(captchaCheckBox);
					captchaCheckBox.click();
					driver.switchTo().defaultContent(); // Always switch back after interacting with iframe
					waitUntillElementClickable(loginButton);
					assert loginButton.isEnabled();
					loginButton.click();
				} 
			} catch (org.openqa.selenium.NoSuchElementException e) {
				logger.info("Captcha iframe not present, skipping captcha verification.");
			}
			Thread.sleep(1000);
			assert userPassword.isDisplayed();
			waitUntillElementVisible(userPassword);
			userPassword.sendKeys(readYaml.readData(storeName).get("password").toString());
			logger.info("Password Entered");
			waitUntillElementClickable(mainLoginButton);
			assert mainLoginButton.isEnabled();
			mainLoginButton.click();
			logger.info("Login Button Clicked");
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		dashboardPage = new dashboardPage(driver);
	}

}
