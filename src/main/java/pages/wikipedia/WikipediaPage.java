package pages.wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class WikipediaPage {
    protected WebDriver driver;
    protected WebElement searchField;
    protected WebElement searchButton;

    private WebDriverWait wait;

    public WikipediaPage (WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 20);
    }

    /**
     * Отправка поискового запроса в поле поиска в Википедии
     * @param word - поисковый запрос
     */
    public void find(String word) {
        searchField = driver.findElement(By.xpath("//input[contains(@class, 'search-box')]"));
        searchField.click();
        searchField.sendKeys(word);

        searchButton = driver.findElement(By.xpath("//input[@id = 'searchButton']"));
        searchButton.click();
    }


    /**
     * Получение таблицы на странице Википедии с помощью название заголовка таблицы
     * @param name - название искомой таблицы
     * @return - Матрица, содержащая искомую таблицу
     */
    public List<List<String>> getTableByName (String name) {
        String xpath = String.format("//table[caption[contains(. , '%s')]]", name);

        WebElement tableElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(xpath)
        ));

        // Пропуск заголовка таблицы
        List<WebElement> rows = tableElement.findElements(By.xpath(".//tr[td]"));

        List<List<String>> table = new ArrayList<>();

        // Распределяем ячейки таблицы по матрице
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            List<String> rowData = new ArrayList<>();

            for (WebElement cell : cells) {
                rowData.add(cell.getText().trim());
            }

            table.add(rowData);
        }

        return table;
    }
}
