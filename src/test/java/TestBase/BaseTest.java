package TestBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;  //log4j2
import org.apache.logging.log4j.Logger;   // log4j2
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseTest {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;

	@BeforeClass(groups= {"Sanity","Regression","Master"})
	@Parameters({"OS" , "browser"})
	public void setup(String os ,String br) throws IOException {
		
		
		//loading config.properties file 
		FileReader file =new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		logger = LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase()) {
		
		case "chrome"  : driver =new ChromeDriver();break;
		case "edge" : driver = new EdgeDriver();break;
		case "firefox" : driver =new FirefoxDriver();break;
		default : System.out.println("Invalid browser name ..."); return ;
 		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//remove the hard code read the inout by config.properties file
//		driver.get("http://localhost/OpencartSite/");
		driver.get(p.getProperty("appURL1"));
		
		driver.manage().window().maximize();

	}

	@AfterClass
	public void tearDown() {

	}
	
	public String randomeString() {

		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;

	}

	public String randomeNumber() {

		String generatedNumber = RandomStringUtils.randomNumeric(10);
		return generatedNumber;

	}
	public String randomAlphaNumeric() {

		String generatedPass = RandomStringUtils.randomAlphabetic(8);
		return generatedPass;

	}
	public String captureScreen(String tname) {
		String timestamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot=(TakesScreenshot)driver;
		File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname + "_"+ timestamp + ".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}

}
