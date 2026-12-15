package parabank.parasoft.com.UTILITIES;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
    
	
	   Properties pobj=new Properties();
       public String getDataFromPropertiesFile(String key) throws IOException {
		
		
		FileInputStream fis= new FileInputStream("./src/test/resources/parabankCD.propeties/parabankCD.properties");
		
		pobj.load(fis);
		String data = pobj.getProperty(key);
		
		return data;

	}


        public String getPropertyKey(String Key) {
        	return pobj.getProperty(Key);
        }
}
