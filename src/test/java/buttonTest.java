import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.Point;
import org.openqa.selenium.Dimension;

import java.awt.*;

public class buttonTest {
    WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage(){
        driver = new ChromeDriver();
        Dimension newSize = new Dimension(800,600);
        driver.manage().window().setSize(newSize);
        driver.get("https://leafground.com/button.xhtml;jsessionid=node01lkd7qxlbgmn1jn4cuoirhrt73462241.node0");
    }

    @Test
    //click and confirm tittle
    public void testButton(){
        driver.findElement(By.xpath("//button[@id='j_idt88:j_idt90']")).click();
        String expectedTittle = "Dashboard";
        String actualtTittle = driver.getTitle();

       if(expectedTittle.equals(actualtTittle)){
            System.out.println("Actual title same as expected");
        } else {
            System.out.println("Actual title not same as expected");
        }
        //Assert.assertEquals(actualtTittle,expectedTittle,"Tittle miss meching");

        //find the position of the submit button
        driver.navigate().back();

        WebElement getPosition = driver.findElement(By.id("j_idt88:j_idt94"));
        Point xyPoints = getPosition.getLocation();
        int x = xyPoints.getX();
        int y = xyPoints.getY();
        System.out.println("X position is : " + x + "Y position is : " + y);

       // find the save button color
        WebElement getColor = driver.findElement(By.id("j_idt88:j_idt96"));
        String color = getColor.getCssValue("background-color");
        System.out.println("Button color is : " + color);

        // find with and height in this button
        WebElement hwFindin = driver.findElement(By.id("j_idt88:j_idt98"));
        int height = hwFindin.getSize().getHeight();
        int width = hwFindin.getSize().getWidth();

        System.out.println("Button height is : " + height + "Button width is : " + width);
    }

}
