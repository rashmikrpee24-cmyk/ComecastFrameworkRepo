package Day46;

import java.time.Duration;

import org.testng.annotations.BeforeClass;

public class OrangeHRM {
@BeforeClass
void setup() {
	driver=new chromeDriver();
	driver.manage().timeouts().implictiyWait(Duration.ofSeconds(20));
	driver.get();
	driver.manage().window().maximize();
}
}
