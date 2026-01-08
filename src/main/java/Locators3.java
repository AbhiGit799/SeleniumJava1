import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Locators3 {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);

        //Implicit wait
        //Globally applicable
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        //Incorrect Password
        driver.findElement(By.id("inputUsername")).sendKeys("Abhishek Choubey");
        driver.findElement(By.name("inputPassword")).sendKeys("rahulshettya");
        driver.findElement(By.className("signInBtn")).click();

        //CSSSelector
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

        //Forget Password
        //Link Text
        driver.findElement(By.linkText("Forgot your password?")).click();

        //Xpath
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("John12@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("1234567890");

        //Clearing the email textbox using index xpath-selector
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();

        //Reentering new email using index CSS-selector
        driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("John741@gmail.com");

        //xpath parent to child
        System.out.println(driver.findElement(By.xpath("//form/h2")).getText());
        //clearing phone number
        driver.findElement(By.xpath("//form/input[3]")).clear();

        //Reentering phone number
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("8956231470");

        driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();

        //Css Parent-child
        System.out.println(driver.findElement(By.cssSelector("form p")).getText());


    }
}
