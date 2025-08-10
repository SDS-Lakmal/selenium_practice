import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.sql.SQLOutput;
import java.util.List;

public class linkExample {
    WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/link.xhtml;jsessionid=node01xey4wyhrx8hj1jrym7gym0s1x3389380.node0");
    }

    @Test
    public void linkTest(){
        WebElement homeLink = driver.findElement(By.linkText("Go to Dashboard"));
        homeLink.click();
        driver.navigate().back();

       WebElement wherToGo = driver.findElement(By.partialLinkText("Find the URL"));
       String path = wherToGo.getAttribute("href");
       System.out.println("This link is go to : " + path);

       //find broken element
       WebElement brokenLink = driver.findElement(By.linkText("Broken?"));
       brokenLink.click();
       String title = driver.getTitle();
       if(title.contains("404")){
           System.out.println("This link is broken");
       }else{
           System.out.println("this link is not broken");
       }
        driver.navigate().back();

       //find all the links in the page
        List<WebElement> totalLinke = driver.findElements (By.tagName("a"));
        int pageLinkCount = totalLinke.size();
        System.out.println("Number of link : " +pageLinkCount);

        WebElement homeLink1 = driver.findElement(By.linkText("Go to Dashboard"));
        homeLink1.click();
        driver.navigate().back();

        //find current page links
        WebElement countOfLayoutLinks = driver.findElement(By.className("layout-main-content"));
        List<WebElement> totalPageLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total number of link in this page : " + totalPageLinks.size());
    }


}
