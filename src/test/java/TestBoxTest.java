import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.sql.SQLOutput;
import java.util.List;

public class TestBoxTest {

    WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/input.xhtml;jsessionid=node0qnpud0c16hzs10r2721mdjuv13429136.node0");
    }
    @Test
    //Type your name
    public void textBoxTest(){
        WebElement name = driver.findElement(By.id("j_idt88:name"));
        name.sendKeys("Sanjula");

        //Append Country to this City
        WebElement country = driver.findElement(By.id("j_idt88:j_idt91"));
        country.sendKeys("Sri Lanka");

        //Verify if text box is disabled
        boolean enable = driver.findElement(By.id("j_idt88:j_idt93")).isEnabled();
        System.out.println("This test box is : " + enable);

        //Clear the typed text
        WebElement clear = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt95']"));
        clear.clear();

        //Retrieve the typed text.
        WebElement findText = driver.findElement(By.id("j_idt88:j_idt97"));
        String value = findText.getAttribute("value");
        System.out.println("value");

        //Type email and Tab. Confirm control moved to next element.
        WebElement email = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt99']"));
        email.sendKeys("sanjula14@gmail.com" + Keys.TAB + "My name is sanjula and I am 24 years old");
    }


}
