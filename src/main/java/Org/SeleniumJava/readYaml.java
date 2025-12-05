package Org.SeleniumJava;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Map;

import org.yaml.snakeyaml.Yaml;

public class readYaml {

	public static Map<String, Object> readData(String storeName) {
		Yaml yaml = new Yaml();
		try {
			Map<String, Map<String, Object>> yamlData = yaml.load(new FileInputStream("..\\SeleniumJava\\src\\main\\resources\\credentials.yaml"));
			Map<String, Object> storeData=yamlData.get(storeName);
			return storeData;
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public static void main(String[] args) {
						System.out.println(readYaml.readData("gilli").get("url").toString());
	}
}
