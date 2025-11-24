package pages.cbr;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CbrExchangeRatesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CbrExchangeRatesPage (WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Получение курса валюты по ее названию
     * @param currency - название валюты
     * @return - курс искомой валюты
     */
    public Double getExchangeRateByCurrencyName (String currency) {
        String xpath = String.format("//tr[td[contains(., '%s')]]", currency);

        //Поиск нужного веб-элемента
        wait = new WebDriverWait(driver, 10);
        WebElement currencyString = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(xpath)
        ));

        //Взятие курса из поля с курсом в найденном веб-элементе
        WebElement rateCell = currencyString.findElement(By.xpath("./td[5]"));
        String rateText = rateCell.getText().trim();
        double rate = Double.parseDouble(rateText.replace(',', '.'));

        return rate;
    }
}
