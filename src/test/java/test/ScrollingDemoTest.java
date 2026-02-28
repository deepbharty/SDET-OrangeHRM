package test;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollingDemoTest {

    private WebDriver driver;


    @Test(priority = 0)

    public void launchBrowser(){

       driver =new ChromeDriver();

        driver.manage().window().maximize();

        driver.navigate().to("https://timesofindia.indiatimes.com/");
    }


    @Test(priority = 1)

    public void ScrollToTheBottom(){

        JavascriptExecutor js=(JavascriptExecutor)driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        System.out.println("Page is scrolled down");

    }

    @Test(priority = 2)

    public void ScrollTowardsTop(){

        JavascriptExecutor js=(JavascriptExecutor)driver;

        js.executeScript("window.scrollTo(0, 0)");

        System.out.println("Page is scrolled Up");



    }
}
