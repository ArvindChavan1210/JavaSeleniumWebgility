package Org.SeleniumJava.ShopifyMewebg;

import java.util.Random;

import org.testng.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class testClass {
	
	 public static void main(String[] args) {
		String name="gid://shopify/CompanyContactRoleAssignment/9785311294";
		String[] ele=name.split("/");
		String req=ele[3];
		System.out.println(req);
				
		String comp="ASIA Dynamics";
		Random rand=new Random();
		int num=rand.nextInt(10000000, 100000000);
		String PONumber ="PO#-"+String.valueOf(num);
		System.out.println(PONumber);
	 }
	 
	 @DataProvider
	 public Object[][] getData() {
	     Object[][] data = new Object[10][1];
	     for (int i = 0; i < 10; i++) {
	         data[i][0] = i + 1; // you can also pass test-specific data
	     }
	     return data;
	 }

	 @Test(dataProvider = "getData")
	 public void runTestWithData(int iteration) {
	     System.out.println("Run #" + iteration);
	     // Your test logic here
	 }
	 
	 @Test(invocationCount = 10)
	 public void testRun() {
		 int i=0;
		 System.out.println("Run #"+ i);
		 i++;
	 }

}
