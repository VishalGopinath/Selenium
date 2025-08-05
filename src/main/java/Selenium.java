import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Selenium {
    public static void main(String[] args) {
      /*  WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(); // More flexible declaration
        */
        
        System.setProperty("webdriver.chrome.driver", "D:/Vishal/ChromeDriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.co.in"); // Corrected URL

    
    }
}
