import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class windowTest {

    WebDriver driver;

    @BeforeTest
    public void chromeSetting() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/window.xhtml;jsessionid=node01vgfaqyke40k013gjn4pvvr1553491134.node0");
    }

    @Test
    public void window() {

        //Click and Confirm new Window Opens

        String oldWindow = driver.getWindowHandle();
        System.out.println("parent window : " + oldWindow);

        WebElement button = driver.findElement(By.xpath("//*[@id='j_idt88:new']//span"));
        button.click();

        Set<String> windowSize = driver.getWindowHandles();
        System.out.println("window size : " + windowSize.size());

        for (String newWindow : windowSize) {
            System.out.println(newWindow);
            driver.switchTo().window(newWindow);
            System.out.println("page tittle is : " + driver.getTitle());
        }

        driver.close();
        driver.switchTo().window(oldWindow);

        WebElement button2 = driver.findElement(By.xpath("//*[@id='j_idt88:new']//span"));
        Boolean pageTittle = button2.isDisplayed();
        System.out.println("Find button : " + pageTittle);


        //another way to Click and Confirm new Window Opens

       /* List<String> list = new ArrayList<String>(windowSize);
        if(list.size() > 1){
            System.out.println("chlild tab tittle : " +driver.getTitle());
        }

        driver.close();
        driver.switchTo().window(oldWindow);

        WebElement button2 = driver.findElement(By.xpath("//*[@id='j_idt88:new']//span"));
        Boolean displayTittle = button2.isDisplayed();
        System.out.println("Tittle : " + displayTittle);*/

        //Find the number of opened tabs
        WebElement multipleButton = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt91']/span"));
        multipleButton.click();
        Set<String> multiWindows = driver.getWindowHandles();
        int noOfMultiwindows = multiWindows.size();
        System.out.println("No of multiwindows : " + noOfMultiwindows);


        //Close all windows except Primary
        WebElement closeWindoButton = driver.findElement(By.id("j_idt88:j_idt93"));
        closeWindoButton.click();

        Set<String> windowHandle = driver.getWindowHandles();
        for (String allWindow : windowHandle) {
            if (!allWindow.equals(oldWindow)) {
                driver.switchTo().window(allWindow);
                driver.close();
            }
        }
        //driver.close(); --> Close the single browser window driver which forcus on
        //driver.quit(); --> Close the all browser windows
    }

}
