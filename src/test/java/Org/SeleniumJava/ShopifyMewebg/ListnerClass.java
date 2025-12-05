package Org.SeleniumJava.ShopifyMewebg;

import org.testng.ITestListener;
import org.testng.ITestResult;


public class ListnerClass implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		
		ITestListener.super.onTestFailure(result);
	}

}
