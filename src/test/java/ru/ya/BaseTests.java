package ru.ya;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class BaseTests {
    protected WebDriver driver;

    @BeforeEach
    public void before() {
        // Проперти для Windows
        //System.setProperty("webdriver.chrome.driver", "C:\\Files\\WebDrivers\\chromedriver.exe");

        // Проперти для Mac OS
        System.setProperty("webdriver.chrome.driver", "/Users/sergeyluzhin/Documents/Intellij IDEA/Java QA/WebDrivers/chromedriver");

        System.setProperty("webdriver.chrome.silentOutput", "true");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        //chromeDriver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
        //chromeDriver.manage().timeouts().setScriptTimeout(30, TimeUnit.SECONDS);
    }

    @AfterEach
    public void after(){
        driver.quit();
    }


}