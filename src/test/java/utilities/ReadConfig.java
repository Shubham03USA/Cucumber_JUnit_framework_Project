package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig 
{
	Properties prop;
	public  ReadConfig() throws Throwable
	{
		prop = new Properties(); 
		FileInputStream fi = new FileInputStream("config.properties");
		prop.load(fi);
	}
	
	public String getBrowser()
	{
		String value = prop.getProperty("browser");
		if(value!=null)
		return value;
		else
			throw new RuntimeException("Url not specified in config file");
	}

}
