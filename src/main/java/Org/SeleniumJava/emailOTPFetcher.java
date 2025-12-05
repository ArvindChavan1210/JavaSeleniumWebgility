package Org.SeleniumJava;

import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.*;
import javax.mail.search.FlagTerm;


public class emailOTPFetcher {
	
	public static String fetchOTP(String email, String password) {
        String host = "imap.gmail.com"; // or use your email provider's IMAP server
        Properties properties = new Properties();

        properties.put("mail.store.protocol", "imaps");

        try {
            Session emailSession = Session.getDefaultInstance(properties);
            Store store = emailSession.getStore();
            store.connect(host, email, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            // Get unread messages
            Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));

            for (int i = messages.length - 1; i >= 0; i--) {
                Message message = messages[i];
                String content = message.getContent().toString();

                // Look for 6-digit code
                Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                Matcher matcher = pattern.matcher(content);
                if (matcher.find()) {
                    return matcher.group();
                }
            }

            inbox.close(false);
            store.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
	
	public static void main(String[] args) {
	System.out.println(fetchOTP("arvind.chavan@webgility.com", "Webgility@2024"));
	}

}
