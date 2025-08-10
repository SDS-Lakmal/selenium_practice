import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class calenderTest {
    WebDriver driver;

    @BeforeTest
    public void chrome(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
    }

    @Test
    public void date(){

        driver.switchTo().frame(driver.findElement(By.xpath("//*[@id='content']/iframe")));
        WebElement dateBar = driver.findElement(By.id("datepicker"));
        dateBar.click();

        passDate("April", "2024", "12");

    }

    public void passDate(String month, String year , String date ){
        while (true){
            String currentMonth = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div/span[1]")).getText();
            String currenYear = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div/span[2]")).getText();

            if(currentMonth.equals(month) && currenYear.equals(year)){
                break;
            } else{
                driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/a[1]/span")).click();
            }
        }
        List<WebElement> allDates =  driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
        for(WebElement checkDate : allDates){
            if(checkDate.getText().equals(date)){
                checkDate.click();
            }
        }

    }

    public void futureDate(String month, String year , String date){
        while (true){
            String currentMonth = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div/span[1]")).getText();
            String currenYear = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div/span[2]")).getText();

            if(currentMonth.equals(month) && currenYear.equals(year)){
                break;
            } else{
                driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/a[2]")).click();
            }
        }
        List<WebElement> allDates =  driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
        for(WebElement checkDate : allDates){
            if(checkDate.getText().equals(date)){
                checkDate.click();
            }
        }
    }
}
