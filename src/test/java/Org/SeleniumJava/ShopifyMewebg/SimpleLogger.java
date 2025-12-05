package Org.SeleniumJava.ShopifyMewebg;

import java.util.logging.Logger;

public class SimpleLogger {

	private static final Logger logger = Logger.getLogger(SimpleLogger.class.getName());

    public static void main(String[] args) {
        logger.info("Info level log");
        logger.warning("Warning level log");
        logger.severe("Severe level log");
    }
}
