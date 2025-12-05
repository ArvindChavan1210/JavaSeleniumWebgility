package Org.SeleniumJava;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseClass {

    protected WebDriver driver;

    /**
     * @param xmlBrowser browser value from TestNG XML parameter
     */
    
    @Parameters("browser")
    @BeforeClass
    public void setup(String xmlBrowser) throws IOException {
        // First, try reading from system property (Maven CLI)
        String browser = System.getProperty("browser");

        // If Maven CLI not provided, fallback to TestNG XML parameter
        if (browser == null || browser.isEmpty()) {
            browser = xmlBrowser;
        }

        // Default to Chrome if nothing is provided
        if (browser == null || browser.isEmpty()) {
            browser = "chrome";
        }

        System.out.println("Running tests on browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs",
                    Map.of(
                            "credentials_enable_service", false,
                            "profile.password_manager_enabled", false,
                            "profile.default_content_setting_values.automatic_downloads", 1
                    ));
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-application-cache");
            options.addArguments("--disable-autofill-keyboard-accessory-view");
            options.addArguments("--disable-features=BlockInsecurePrivateNetworkRequests");

            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();

        } else {
            throw new RuntimeException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
    }

    // Optional cleanup
    @org.testng.annotations.AfterClass
    public void tearDown() {
        if (driver != null) {
//            driver.quit();
        }
    }
}
