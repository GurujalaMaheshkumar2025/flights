package requirements;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigurationFiles {
 Properties pr;
 public ConfigurationFiles() throws Exception{
	 String Path="C:\\Users\\HP\\eclipse-workspace\\FlightsBooking\\src\\test\\resources\\Resources\\OneTimeData.properties";
	 FileInputStream fin=new FileInputStream(Path);
	 pr=new Properties();
	 pr.load(fin);
 }
 public String getbrowser()
 {
	 return pr.getProperty("browser");
 }
 public String geturl() {
	 return pr.getProperty("url");
 }
}
