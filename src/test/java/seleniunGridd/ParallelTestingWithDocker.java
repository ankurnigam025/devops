package seleniunGridd;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTestingWithDocker {
	public WebDriver driver;
	@Parameters({"bname"})
  @Test
  public void Cross_Browser_Testing(String bname) throws MalformedURLException 
  {
	  
	  
	  if(bname.equals("chrome"))
	  {
		  ChromeOptions options = new ChromeOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
	  }
	  else if(bname.equals("Firefox"))
	  {
		  FirefoxOptions options = new FirefoxOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
		  
	  }
	  else if(bname.equals("Edge"))
	  {
		  EdgeOptions options = new EdgeOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
	  }
	  
	  System.out.println("remote driver connectivity is completed");
	  
	  driver.get("https://www.amazon.in");
	  
	  System.out.println(driver.getTitle());
	  
  }

}
