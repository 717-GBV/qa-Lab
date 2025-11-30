package org.lab.lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchPageObject extends MainPageObject{
    private static final String
    SEARCH_INIT_ELEMENT = "//*[contains(@text, 'Поиск по Википедии')]",
    SEARCH_INPUT = "//*[contains(@text, 'Поиск по Википедии')]",
    SEARCH_RESULT = "//*[@class='android.widget.TextView' and contains(@text, '{SUBSTRING}')]",
    SEARCH_RESULT_BY_TEXT = "//*[contains(@text, '{SUBSTRING}')]",
    ARTICLE_TITLE = "//*[contains(@text, 'DNS (компания)')]",
    ARTICLE_SAVE_BUTTON = "//*[@content-desc='Сохранить']",
    ADD_TO_READING_LIST = "//*[@text='Добавить в список']",
    FOLLOW_TO_LIST = "//*[@text='Посмотреть список']",
    READING_LIST_NAME = "//*[@text='Мой список для чтения']",
    NEW_READING_LIST_NAME = "//*[@text='Название этого списка']",
    OK_BUTTON = "//*[@text='ОК']",
    READING_LIST_ITEM = "//*[@text='{SUBSTRING}']",
    READING_LIST_MENU = "//*[@content-desc='Ещё']",
    DELETE_LIST_BUTTON = "//*[@text='Удалить список']";


    public SearchPageObject(AppiumDriver driver) {
        super(driver);
    }

    public void initSearchInput() {
        this.waitForElementAndClick(By.xpath(SEARCH_INIT_ELEMENT),
                "Невозможно нажать на поле ввода", 15);
    }

    public void typeSearchLine(String search_line) {
        this.waitForElementAndSendKeys(By.xpath(SEARCH_INPUT), search_line,
                "Невозможно ввести текст в поле поиска", 15);
    }

    public void typeNameNewList(String list_name) {
        this.waitForElementAndSendKeys(By.xpath(NEW_READING_LIST_NAME), list_name,
                "Невозможно ввести текст в поле названия", 15);
    }

    private static String getResultSearchElement(String substring) {
        return SEARCH_RESULT.replace("{SUBSTRING}", substring);
    }

    private static String getResultByText(String substring) {
        return SEARCH_RESULT_BY_TEXT.replace("{SUBSTRING}", substring);
    }

    public void waitForSearchResult(String substring) {
        String search_result_xpath = getResultSearchElement(substring);
        this.waitForElementPresent(By.xpath(search_result_xpath),
                "Невозможно найти результат поиска: " + substring, 15);
    }

    public void clickSearchResult(String substring) {
        String search_result_xpath = getResultByText(substring);
        this.waitForElementAndClick(By.xpath(search_result_xpath),
                "Невозможно кликнуть на результат поиска: " + substring, 15);
        this.wait(2);
    }

    public String getArticleTitle() {
        return this.waitForElementAndGetText(By.xpath(ARTICLE_TITLE),
                "Невозможно найти заголовок статьи", 15);
    }

    public void clickSavePage() {
        this.waitForElementAndClick(By.xpath(ARTICLE_SAVE_BUTTON),
                "Невозможно нажать на кнопку сохранить", 15);
    }

    public void clickAddToReadingList() {
        this.waitForElementAndClick(By.xpath(ADD_TO_READING_LIST),
                "Невозможно нажать на 'Добавить в список для чтения'", 15);
    }

    public void clickAddToMyList() {
        this.waitForElementAndClick(By.xpath(READING_LIST_NAME),
                "Невозможно выбрать мой список", 15);
    }

    public void clickFollowToMyList() {
        this.waitForElementAndClick(By.xpath(FOLLOW_TO_LIST),
                "Невозможно перейти в список", 15);
    }

    public void clickReadingListMenu() {
        this.waitForElementAndClick(By.xpath(READING_LIST_MENU),
                "Невозможно нажать на меню списка чтения", 15);
    }

    public void clickDeleteList() {
        this.waitForElementAndClick(By.xpath(DELETE_LIST_BUTTON),
                "Невозможно нажать на 'Удалить список'", 15);
    }

    public void clickOk() {
        this.waitForElementAndClick(By.xpath(OK_BUTTON),
                "Невозможно нажать ОК", 15);
    }

    public void waitForReadingListItemNotPresent(String itemName) {
        String itemXpath = READING_LIST_ITEM.replace("{SUBSTRING}", itemName);
        this.waitForElementNotPresent(By.xpath(itemXpath),
                "Элемент '" + itemName + "' все еще присутствует в списке", 5);
    }
}
