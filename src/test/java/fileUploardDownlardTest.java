import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;

public class fileUploardDownlardTest {
    WebDriver driver;

    @BeforeTest
    public void chromeSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/file.xhtml;jsessionid=node0dnqpnh56xm53ndwr2ng31fis3596030.node0");
    }

    @Test
    public void downloard(){
        WebElement button = driver.findElement(By.id("j_idt93:j_idt95"));
        button.click();

        File file = new File("C:\\Users\\sanju\\Downloads");
        File[] allFiles = file.listFiles();
        for(File checkFile : allFiles){
            if(checkFile.getName().equals("TestLeaf Logo.png")){
                System.out.println("File downloarded!");
                break;
            }
        }
    }
    @Test
    public void uploard() throws AWTException {
        WebElement uploardButton = driver.findElement(By.id("j_idt88:j_idt89"));
        uploardButton.click();

//        String data = "C:\\Users\\sanju\\Downloads\\TestLeaf Logo.png";
//        StringSelection selection = new StringSelection(data);
//        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
//
//        Robot robot = new Robot();
//        robot.keyPress(KeyEvent.VK_CONTROL);
//        robot.keyPress((KeyEvent.VK_V));
//        robot.keyRelease(KeyEvent.VK_CONTROL);
//        robot.keyRelease(KeyEvent.VK_V);
//
//        robot.keyPress(KeyEvent.VK_ENTER);
//        robot.keyRelease(KeyEvent.VK_ENTER);

        //another way ( me widiya karanna puluwan input type = file unoth witharai

        String data = "C:\\Users\\sanju\\Downloads\\TestLeaf Logo.png";
        WebElement uploardButtonAnotherWay = driver.findElement(By.id("j_idt88:j_idt89_input"));
        uploardButtonAnotherWay.sendKeys(data);
        
    }
}
