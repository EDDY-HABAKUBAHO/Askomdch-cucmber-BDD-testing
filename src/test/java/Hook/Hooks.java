package Hook;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.util.Properties;

public class Hooks {
    public  static WebDriver driver;
    public static Properties properties;

    @Before
    public void setUp() throws Exception {

        // Load configuration
        properties = new Properties();
        FileInputStream fis =
                new FileInputStream("src/test/resources/config.properties");
        properties.load(fis);

        // Launch browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open base URL
        driver.get(properties.getProperty("base.url"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
