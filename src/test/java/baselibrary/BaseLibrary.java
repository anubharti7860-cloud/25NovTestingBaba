package baselibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class BaseLibrary {
	
	
@Test
	public void launchurl()
	{
		
		
		WebDriver driver = new ChromeDriver();
<<<<<<< HEAD
		driver.get("https://testingbaba.com/old ");
=======
		driver.get("https://testingbaba.com/old");
>>>>>>> 2a3b49913d72227236b3e9be2c42709c0b30f927
		
	}

}
