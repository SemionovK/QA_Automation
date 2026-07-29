package start;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HomeWork1 {
    WebDriver driver = new ChromeDriver();

    @Test
    public void phoneBookTests(){
        driver.get("https://");
        driver.manage().window().maximize();
        pause(2000);



        driver.quit();
    }

    public void pause(int time){
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
