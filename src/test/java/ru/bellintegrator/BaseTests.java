package ru.bellintegrator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class BaseTests {
    protected WebDriver chromeDriver;

    @BeforeEach
    public void before() {
        //System.setProperty("webdriver.chrome.driver", "C:\\Files\\WebDrivers\\chromedriver.exe");
        System.setProperty("webdriver.chrome.driver", "/Users/sergeyluzhin/Documents/Intellij IDEA/Java QA/WebDrivers/chromedriver");

        System.setProperty("webdriver.chrome.silentOutput", "true");

        //System.setProperty("webdriver.chrome.driver","C:\\tmp\\chromedriver.exe");

        //System.setProperty("webdriver.chrome.driver",System.getenv("CHROME_DRIVER"));
        chromeDriver = new ChromeDriver();
        chromeDriver.manage().window().maximize();
        chromeDriver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        //chromeDriver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
        //chromeDriver.manage().timeouts().setScriptTimeout(30, TimeUnit.SECONDS);
    }

    @AfterEach
    public void after(){
        chromeDriver.quit();
    }


}
