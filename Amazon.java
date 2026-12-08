import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
        driver.findElement(By.xpath("//input[@id='1']")).sendKeys("9172533155");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='xqOMQN FFO0ui']")).click();

        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Mobile");



        Thread.sleep(3000);


    }

}
