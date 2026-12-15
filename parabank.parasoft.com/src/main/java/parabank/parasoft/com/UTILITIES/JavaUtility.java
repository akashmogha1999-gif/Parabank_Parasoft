package parabank.parasoft.com.UTILITIES;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
    	//generate the random number
    	Random random = new Random();
    	int randomInt = random.nextInt(1000000);
    	return randomInt;
    }
    
    public String getSystemDateInFormatDDMMYYYY() {
    	Date date = new Date();
    	SimpleDateFormat simp = new SimpleDateFormat("dd-MM-yyyy");
    	String actDate = simp.format(date);
    	return actDate;
    }

    public String getSystemDateInFormatYYYYMMDD() {
    	Date date = new Date();
    	SimpleDateFormat simp = new SimpleDateFormat("yyyy-MM-dd");
    	String actDate = simp.format(date);
    	return actDate;
    }
    
    public String generateRandomString(int length) {

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        StringBuilder sb = new StringBuilder();

        Random random = new Random();

        for (int i = 0; i < length; i++) {

            int index = random.nextInt(characters.length());

            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }
    
        public String generateUsername() {

            return "User" + getRandomNumber()+ generateRandomString(0);
        }
        
        public String generatePassword() {
        	return "Password" + getRandomNumber() + generateRandomString(0);
        }
        
        public String ConfirmPassword() {
        	return "ConfirmPassword" + getRandomNumber() + generateRandomString(0);
        }
        
        
    }
    

    
    
    
    
    
    
    
    

