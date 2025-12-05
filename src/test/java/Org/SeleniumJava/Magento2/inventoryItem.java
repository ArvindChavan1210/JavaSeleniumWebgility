package Org.SeleniumJava.Magento2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

public class inventoryItem {

	public static HashMap<String, String> inventoryItemMagento2() {
		
		List<String> manufacturers = Arrays.asList("P & G", "Johnson & Johnson", "Palmolive",
				"Kraft Heinz", "General Mills", "PepsiCo", "Mondelez International", "Kellogg", "Clorox", "Hershey");

		List<String> productNames = Arrays.asList("Olive Oil", "Almond Butter", "Whole Wheat Pasta", "Greek Yogurt",
				"Gluten Free Oats", "Dark Chocolate", "Herbal Shampoo", "Aloe Vera Gel", "Vitamin C Tablets",
				"Green Tea", "Natural Honey", "Multigrain Bread", "Organic Peanut Butter", "Coconut Oil", "Quinoa",
				"Protein Powder", "Apple Juice", "Basmati Rice", "Coffee Beans", "Hand Sanitizer", "Face Moisturizer",
				"Shampoo & Conditioner", "Energy Bars", "Cheddar Cheese", "Lip Balm","Sunflower Oil","Peanut Butter",
				"Brown Rice","Oatmeal","Herbal Tea","Dark Coffee","Shampoo","Conditioner","Body Lotion","Face Wash",
				"Multivitamins","Apple Cider Vinegar","Soy Sauce","Maple Syrup","Cereal","Granola","Cheese",
				"Yogurt","Tomato Ketchup","Mustard Sauce","Jam","Honey","Organic Sugar","Olive Soap","Essential Oil");
		
		Faker fake=new Faker();
		Random random=new Random();
		int num=random.nextInt(99, 999);
		String number=String.valueOf(num);
		String manName=manufacturers.get(random.nextInt(manufacturers.size()));
		String prodName=productNames.get(random.nextInt(productNames.size()));
		
		String productName=manName+" - "+prodName+"_"+number;
		String SKU="SKU_"+prodName.substring(0, 3)+" "+num;
		String price=fake.commerce().price();
		String quantity=String.valueOf(fake.number().numberBetween(100, 399));
		String longDescription=fake.lorem().paragraph(3);
		String shortDescription=fake.lorem().sentence(5);
		String productWeight=String.valueOf(fake.number().randomDouble(2, 1, 5));
		
		
		HashMap<String, String> productData=new HashMap<String, String>();
		productData.put("name", productName);
		productData.put("sku", SKU);
		productData.put("price", price);
		productData.put("quantity", quantity);
		productData.put("weight", productWeight);
		productData.put("longDescription", longDescription);
		productData.put("shortDescription", shortDescription);

		return productData;
		
	}
	
	public static void main(String[] args) {
		inventoryItemMagento2();
	}

}
