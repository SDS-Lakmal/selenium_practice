import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import javax.lang.model.element.Element;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;

public class actionMouseTest {
    WebDriver driver;

    @BeforeTest
    public void chromeSetup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }

    @Test
    public void mouseActionTest(){
        driver.get("https://leafground.com/drag.xhtml;jsessionid=node0197zlii1bcfv7a3nbga3go5ev3498845.node0");
       /* Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.id("menuform:j_idt37"))).perform();
        action.moveToElement(driver.findElement (By.id("menuform:j_idt38"))).perform();
        action.moveToElement(driver.findElement(By.id("menuform:j_idt39"))).perform();*/

        //or

        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.id("menuform:j_idt37")))
              .moveToElement(driver.findElement(By.id("menuform:j_idt38")))
                .moveToElement(driver.findElement(By.id("menuform:j_idt39"))).perform();

        //drag and droup
        WebElement from = driver.findElement(By.id("form:drag"));
        WebElement to = driver.findElement(By.id("form:drop"));

       // action.clickAndHold(from).moveToElement(to).release(to).perform(); //1st way
        action.dragAndDrop(from , to ).perform();

        //Range Slider
        WebElement sliderPoint1 = driver.findElement(By.xpath("//*[@id='form:j_idt125']/span[1]"));
        System.out.println("Slider point location befor moving " + sliderPoint1.getLocation());
        action.dragAndDropBy(sliderPoint1, 50 ,  0).perform();
        System.out.println("Slider point location after moving " + sliderPoint1.getLocation());


    }

    @Test
    public void mouseActionTest2(){

        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        Actions actions = new Actions(driver);
        WebElement rightClickButton = driver.findElement(By.xpath("/html/body/div/section/div/div/div/p/span"));
        actions.contextClick(rightClickButton).perform();
        driver.findElement(By.xpath("/html/body/ul/li[1]/span")).click();
        Alert popUp = driver.switchTo().alert();
        System.out.println("PopUs message is : " + popUp.getText());
    }



}





