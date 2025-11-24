package ru.ya;

import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.cbr.CbrExchangeRatesPage;
import pages.wikipedia.WikipediaPage;
import pages.yandex.YandexAfterSearch;
import pages.yandex.YandexBeforeSearch;


import java.util.List;

public class Tests extends BaseTests {

    @Feature("Проверка результатов поиска")
    @DisplayName("Проверка результатов поиска, используя паттерн Page Object")
    @ParameterizedTest(name = "{displayName}: {arguments}")
    @CsvSource({"Гладиолус,ozon"})
    public void searchTest(String word, String result) {
        driver.get("https://ya.ru");

        YandexBeforeSearch yandexBeforeSearch = new YandexBeforeSearch(driver);
        yandexBeforeSearch.find(word);

        YandexAfterSearch yandexAfterSearch = new YandexAfterSearch(driver);

        Assertions.assertTrue(yandexAfterSearch.getResults().stream().anyMatch(element -> element.getText().contains(result)),
                "Результаты поиска содержащие " + result + " не найдены для поискового слова " + word);
    }

    @Feature("Проверка курса валют")
    @DisplayName("Проверка курса валют через сайт ЦБ РФ через Яндекс")
    @ParameterizedTest(name = "{displayName}: {arguments}")
    @CsvSource({"Лари, Азербайджанский манат"})
    public void testExchangeRate(String currency1, String currency2) {
        driver.get("https://ya.ru");

        YandexBeforeSearch yandexBeforeSearch = new YandexBeforeSearch(driver);
        yandexBeforeSearch.find("курсы валют");

        YandexAfterSearch yandexAfterSearch = new YandexAfterSearch(driver);
        yandexAfterSearch.openLinkInNewTab("Официальные курсы валют на заданную дату");

        CbrExchangeRatesPage cbrExchangeRatesPage = new CbrExchangeRatesPage(driver);
        Double rateOfCurrency1 = cbrExchangeRatesPage.getExchangeRateByCurrencyName(currency1);
        Double rateOfCurrency2 = cbrExchangeRatesPage.getExchangeRateByCurrencyName(currency2);

        Assertions.assertTrue(rateOfCurrency1 < rateOfCurrency2,
                "Курс " + currency1 + " больше или равен курсу " + currency2);
    }

    /*@Feature("Проверка курса валют")
    @DisplayName("Проверка курса валют через сайт ЦБ РФ напрямую")
    @ParameterizedTest(name = "{displayName}: {arguments}")
    @CsvSource({"Лари, Азербайджанский манат"})
    public void testExchangeRateShort(String currency1, String currency2) {
        driver.get("https://cbr.ru/currency_base/daily/");
        System.out.println(driver.getTitle());

        CbrExchangeRatesPage cbrExchangeRatesPage = new CbrExchangeRatesPage(driver);
        Double rateOfCurrency1 = cbrExchangeRatesPage.getExchangeRateByCurrencyName(currency1);
        Double rateOfCurrency2 = cbrExchangeRatesPage.getExchangeRateByCurrencyName(currency2);

        Assertions.assertTrue(rateOfCurrency1 < rateOfCurrency2,
                "Курс " + currency1 + " больше или равен курсу " + currency2);
    }*/

    @Feature("Проверка таблиц Википедии")
    @DisplayName("Проверка таблицы Википедии “Преподаватели кафедры программирования” на соответсвтие заданным условиям")
    @ParameterizedTest(name = "{displayName}: {arguments}")
    @CsvSource({"Сергей Владимирович, Сергей Адамович"})
    public void testWikipediaTables(String fullName1, String fullName2) {
        driver.get("https://ya.ru");

        YandexBeforeSearch yandexBeforeSearch = new YandexBeforeSearch(driver);
        yandexBeforeSearch.find("таблицы википедия");

        YandexAfterSearch yandexAfterSearch = new YandexAfterSearch(driver);
        yandexAfterSearch.openLinkInNewTab("Википедия:Таблицы");

        WikipediaPage wikipediaPage = new WikipediaPage(driver);
        wikipediaPage.find("Таблица");

        List<List<String>> tableOfFullnames = wikipediaPage.getTableByName("Преподаватели кафедры программирования");

        String[] fullNameParts1 = fullName1.trim().split("\\s+"); //[0] - Имя, [1] - Фамилия
        String[] fullNameParts2 = fullName2.trim().split("\\s+");

        int lastIndex = tableOfFullnames.size() - 1;

        boolean condition =
                tableOfFullnames.get(0).get(1).equals(fullNameParts1[0]) &&
                tableOfFullnames.get(0).get(2).equals(fullNameParts1[1]) &&
                tableOfFullnames.get(lastIndex).get(1).equals(fullNameParts2[0]) &&
                tableOfFullnames.get(lastIndex).get(2).equals((fullNameParts2[1]));

        Assertions.assertTrue(condition,
                "Условие: " + fullName1 + " идёт первым в списке, а " + fullName2 + " последним - НЕ ВЫПОЛНЕНО \n " +
                        "Первым в таблице идет - " + tableOfFullnames.get(0).get(1) + " " + tableOfFullnames.get(0).get(2) + "\n" +
                        "Последним в таблице идет - " + tableOfFullnames.get(lastIndex).get(1) + " " + tableOfFullnames.get(lastIndex).get(2));
    }
}
