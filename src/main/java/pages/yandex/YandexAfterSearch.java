package pages.yandex;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.Set;

public class YandexAfterSearch extends YandexBeforeSearch {
    private List<WebElement> results;

    private WebDriverWait wait;

    public YandexAfterSearch(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, 120);
    }

    /**
     * Получение списка веб-элементов с карточками предложенных сайтов на первой странице поиска
     * @return - веб-элементы найденных страниц
     */
    public List<WebElement> getResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@id, 'search')]//li[contains(@class, 'serp-item_card')]")));
        results = driver.findElements(By.xpath("//ul[contains(@id, 'search')]//li[contains(@class, 'serp-item_card')]"));
        return results;
    }

    /**
     * Открытие ссылки, содержащей искомую строку, в новой вкладке
     * @param word - искомая строка
     */
    public void openLinkInNewTab(String word) {
        // Ожидание прогрузки карточек с ссылками
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@id, 'search')]//li[contains(@class, 'serp-item_card')]")));

        String xpath = String.format("//span[contains(@class,'OrganicTitleContentSpan') and contains(normalize-space(.), '%s')]", word);

        // Получаем идентификаторы текущих открытых вкладок
        Set<String> oldWindows = driver.getWindowHandles();

        // Получаем нужный веб-элемент
        WebElement linkElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(xpath)
        ));

        // Кликаем по полученному веб-элементу
        linkElement.click();

        // Ждём, пока увеличится количество окон в браузере
        wait.until(ExpectedConditions.numberOfWindowsToBe(oldWindows.size() + 1));

        // Находим новую вкладку и переключаемся на нее
        for (String windowHandle : driver.getWindowHandles()) {
            // Сравниваем, чтобы идентификатор новой вкладки не встречался в сете старых вкладок и тогда переходим в нее
            if (!oldWindows.contains(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }
}
