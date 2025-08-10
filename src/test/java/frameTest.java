import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
//import static jdk.internal.agent.Agent.getText;

public class frameTest {
    WebDriver driver;
@BeforeMethod
    public void browserSetting(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/frame.xhtml");
    }

    @Test
    public void frame(){

        //Click Me (Inside frame)

        driver.switchTo().frame(0);
        WebElement button1 = driver.findElement(By.xpath("//button[@id='Click']"));
        button1.click();

        String buttonText = button1.getText();
        System.out.println("Button text is : " +buttonText);

        //Click Me (Inside Nested frame)

        driver.switchTo().defaultContent();
        driver.switchTo().frame(2);
        driver.switchTo().frame("frame2");

        WebElement button2 = driver.findElement(By.id("Click"));
        button2.click();

        String buttonText2 = button2.getText();
        System.out.println("Button text is : " + buttonText2);

        //How many frames in this page?
        
        driver.switchTo().defaultContent();
        List<WebElement> frameCount = driver.findElements(By.tagName("iframe"));
        int size = frameCount.size();

        System.out.println("Frame count is : " +size);

    }
}
