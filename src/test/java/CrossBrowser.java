import net.bytebuddy.implementation.bytecode.Throw;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class CrossBrowser {
    static WebDriver driver;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter browser name");
        String browser = sc.nextLine();
        switch (browser.trim().toLowerCase()) {
            case "chrome" ->
                driver = new ChromeDriver();
            case "edge" ->
                driver = new EdgeDriver();
            case "firefox" ->
                driver = new FirefoxDriver();
            default -> throw new IllegalArgumentException("Invalid browser :" + browser);
           // default -> System.out.println("Invalid browser :" + browser);
        }
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        if(title != null && title.equals("Google")){
            System.out.println("Test case passed");
        }
        else System.out.println("Test case failed");
        driver.quit();
    }
}
