import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class jsExecuterTest {

    WebDriver driver;
    JavascriptExecutor executor;

    @BeforeTest
    public void browser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void executerTest() throws InterruptedException {
        executor = (JavascriptExecutor) driver;

        //set popup message using js
        executor.executeScript("alert('Testing with sanjula');");
        Alert alert = driver.switchTo().alert();
        alert.accept();

        //set input using js
        WebElement textBox = driver.findElement(By.xpath("//*[@id='name']"));
        executor.executeScript("arguments[0].value='Sanjula'", textBox);

        //highlight text
        executor.executeScript("arguments[0].style.color='red'; arguments[0].style.backgroundColor='yellow';",textBox);

        //click the element using js executor
        WebElement radioButton = driver.findElement(By.xpath("//*[@id='male']"));
        executor.executeScript("arguments[0].click();",radioButton);

        //scroling
        scrolling();
    }

    public void scrolling() throws InterruptedException {
        executor.executeScript("window.scrollTo(0,1000);");
        Thread.sleep(4000);
        //chatgpt code
        Long scrollY = (Long) executor.executeScript("return window.scrollY;");
        System.out.println("Current scroll Y position: " + scrollY);

        executor.executeScript("window.scrollTo(0,-1000);");
        //chatgpt code
        Long scrollY2 = (Long) executor.executeScript("return window.scrollY;");
        System.out.println("Current scroll Y position: " + scrollY2);

        //scroll bottom of the page another way
        executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        Thread.sleep(3000);

        //scroll top of the page another way
        executor.executeScript("window.scrollTo(0, 0);");

        //scroll the page till element is visible
        WebElement element = driver.findElement(By.xpath("//*[@id='post-body-1307673142697428135']/div[3]/label"));
        executor.executeScript("arguments[0].scrollIntoView(true);", element); //chatgpt
    }
}

