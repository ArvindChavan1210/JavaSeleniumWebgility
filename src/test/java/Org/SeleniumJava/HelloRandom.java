package Org.SeleniumJava;

import java.util.Random;

public class HelloRandom {

	public static void main(String[] args) {
        Random rand = new Random();
        int number = rand.nextInt(100);
        System.out.println("Random number: " + number);
    }
}
