package Org.SeleniumJava;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

public class abstractClass {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public abstractClass(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(55));
	}

	
	public void waitUntillElementVisible(WebElement Element) {
		wait.until(ExpectedConditions.visibilityOf(Element));
	}
	
	public void waitUntillElementClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public Actions performAction() {
		Actions act=new Actions(driver);
		return act;
	}
	
	public Select selectClass(WebElement element) {
		Select sc=new Select(element);
		return sc;
	}
	
	public void waitUntillListVisible(List<WebElement> elements) {
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}
	
	public void waitUntillElementDissapear(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitUntillUrlToBe(String url) {
		wait.until(ExpectedConditions.urlContains(url));
	}
	
	public List<WebElement> numberOfElementsMoreThan(By locator) {
	    return wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, 0));
	}
	
	public void scrollToElement(WebElement element) {
	    JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
	    jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public Faker fakeData() {
		Faker fake=new Faker();
		return fake;
	}

}
