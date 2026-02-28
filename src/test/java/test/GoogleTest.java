package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class GoogleTest {

    WebDriver driver;
    WebElement element;
    @Test(priority=0)

    public void launchDriver() throws InterruptedException {

        driver=new ChromeDriver();

        driver.navigate().to("https://www.google.com/");
        driver.manage().window().maximize();


        //Dynamic Dropdowns

       element =driver.findElement(By.xpath("//textarea[@title='Search']"));

        element.click();
        element.sendKeys("Trending news");

    Thread.sleep(4000);}

        @Test(priority=1)

        public void selectDropdownValue(){



        List<WebElement> list=driver.findElements(By.xpath("(//ul[@role='listbox'])[1]/li"));

        for(int i=0;i<list.size();i++){

            String text= String.valueOf(list.get(i).getText());

            System.out.println(text);

            if(text.equals("trending news on social media today")){

                list.get(i).click();
                break;
            }
            }
        }

        //driver.quit();
    }

