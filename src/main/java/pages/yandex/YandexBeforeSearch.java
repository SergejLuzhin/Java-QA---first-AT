package pages.yandex;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class YandexBeforeSearch {
    protected WebDriver driver;
    protected WebElement searchField;

    public YandexBeforeSearch(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Отправка поискового запроса в поле поиска на главной странице Яндекса
     * @param word - поисковый запрос
     */
    public void find(String word) {
        searchField = driver.findElement(By.xpath("//textarea[@placeholder='Найдётся всё']"));
        searchField.click();
        searchField.sendKeys(word);
        searchField.sendKeys(Keys.ENTER);
    }
}
