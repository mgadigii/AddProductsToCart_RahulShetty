import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class TestAddProducts_RahulShetty {
    WebDriver driver;
    @Test
    public void addProducts() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        String name = "Brocolli";

        List<WebElement> ProductList = driver.findElements(By.cssSelector(".product-name"));
        for(int i =0;i< ProductList.size();i++)
        {
            String searchitem = ProductList.get(i).getText();
            if(searchitem.contains(name))
            {
            driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
        }
            }
        System.out.println("Add products test executed.");
        Thread.sleep(3000);
        driver.quit();
    }

    @Test
    public void add_multipleProducts() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        String[] name = {"Cucumber","Brocolli","Beetroot"};
        List<WebElement> ProductList = driver.findElements(By.cssSelector(".product-name"));
        Thread.sleep(2000);
        for(int i =0;i< ProductList.size();i++) {
            List productAddList = Arrays.asList(name);
            String item = ProductList.get(i).getText();
            String searchitem = item.split("-")[0].trim();
            if(productAddList.contains(searchitem))
            {
                driver.findElements(By.cssSelector(".product-action")).get(i).click();
            }
        }
        Thread.sleep(3000);
        driver.quit();


    }
}
