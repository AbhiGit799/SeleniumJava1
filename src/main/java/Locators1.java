import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Locators1 {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);

        //Implicit wait
        //Globally applicable
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://rahulshettyacademy.com/locatorspractice/");

//        driver.findElement(By.id("inputUsername")).sendKeys("Abhishek Choubey");
//        driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
//        driver.findElement(By.className("signInBtn")).click();

        //driver.quit();

       // <button class="submit signInBtn" type="submit">Sign In</button>
        // Here, for button we have 2 classes, you can give any one

        // <p class="error">* Incorrect username or password </p>
        // CSS Selector => tagname.classname
        // Ex:  input#inputUsername

        // For without classname,id,name
        // Generic Syntax = Tagname[attribute='value']
        // Ex: Input[placeholder='Username']

        driver.findElement(By.id("inputUsername")).sendKeys("Abhishek Choubey");
        driver.findElement(By.name("inputPassword")).sendKeys("rahulshettya");

        //Implicit wait

        driver.findElement(By.className("signInBtn")).click();
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

    }

}
