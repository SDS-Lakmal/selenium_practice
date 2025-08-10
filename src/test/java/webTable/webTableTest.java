package webTable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class webTableTest {

    WebDriver driver;

    @BeforeTest
    public void browserSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void tblPractice(){
        //how many rows in a table
        int rowCount =  driver.findElements(By.xpath("//table[@id='productTable']//tr//th")).size();
        System.out.println("Rows count is : " + rowCount);

        //how many column in a table
        int columnCount =  driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
        System.out.println("Column count is : " + columnCount);

        //spefied row column data
        String specificData = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[3]//td[3]")).getText();
        System.out.println("Specified row/column is : " +specificData);

        //Retrieve all the data from the table
        for(int i = 1; i <= rowCount; i++){ //row
            for(int j = 1; j < columnCount; j++){ //column
                String tblDta = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+i+"]/td["+j+"]")).getText();
                System.out.println(tblDta);
            }
            System.out.println();
        }

        //print id and name only
       for (int i = 1; i <= rowCount; i++){
           String tblID = driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[1]")).getText();
           String tblName = driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[2]")).getText();
           System.out.println("Table Id is : " + tblID + " \t "+ "Table Name is : " + tblName);

           //find the Tablet price
           if(tblName.equals("Tablet")){
               String tblPrice = driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[3]")).getText();
               System.out.println("Tablet price is : " + tblPrice);
               break;
           }
       }
        //select the all check box
        int pageSize = driver.findElements(By.xpath("//ul[@class='pagination']/li")).size();
        List<WebElement> page = driver.findElements(By.xpath("//ul[@class='pagination']/li"));

        for(int k = 0; k < pageSize; k++){
            page.get(k).click();

            for(int i = 1; i <= rowCount; i++){
                boolean checkBox = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+i+"]/td[4]//input")).isSelected();
                if(!checkBox){
                    driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+i+"]/td[4]//input")).click();
                }
            }

        }

        int tblRow = 1;
        driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+tblRow+"]/td[4]//input")).click();

        }
    }

