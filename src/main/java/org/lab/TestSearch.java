package org.lab;

import org.junit.Assert;
import org.junit.Test;
import org.lab.lib.CoreTestCase;
import org.lab.lib.ui.SearchPageObject;

public class TestSearch extends CoreTestCase {

    @Test
    public void testSearchLays() {
        SearchPageObject SearchPageObject = new SearchPageObject(driver);

        SearchPageObject.initSearchInput();
        SearchPageObject.wait(2);
        SearchPageObject.typeSearchLine("Lay's");
        SearchPageObject.waitForSearchResult("картофельные чипсы компании PepsiCo с множеством различных вкусов");
        SearchPageObject.clickSearchResult("картофельные чипсы компании PepsiCo с множеством различных вкусов");
    }

    @Test
    public void testSearchDNS() {
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        String expectedTitle = "DNS (компания)";

        SearchPageObject.initSearchInput();
        SearchPageObject.wait(2);
        SearchPageObject.typeSearchLine("DNS");
        SearchPageObject.waitForSearchResult("российская торговая сеть по продаже бытовой техники и электроники");
        SearchPageObject.clickSearchResult("российская торговая сеть по продаже бытовой техники и электроники");

        String actualTitle = SearchPageObject.getArticleTitle();

        Assert.assertEquals("Заголовок статьи не совпадает с ожидаемым", expectedTitle, actualTitle);
    }

    @Test
    public void testAddToReadingListAndDelete() {
        SearchPageObject SearchPageObject = new SearchPageObject(driver);
        String searchQuery = "Хоббит, или Туда и обратно";
        String listName = "Хоббит";

        SearchPageObject.initSearchInput();
        SearchPageObject.wait(2);
        SearchPageObject.typeSearchLine("Хоббит, или Туда и обратно");
        SearchPageObject.waitForSearchResult("повесть Джона");
        SearchPageObject.clickSearchResult("повесть Джона");

        SearchPageObject.clickSavePage();
        SearchPageObject.clickAddToReadingList();
        SearchPageObject.typeNameNewList(listName);
        SearchPageObject.clickOk();
        SearchPageObject.clickFollowToMyList();

        SearchPageObject.clickReadingListMenu();
        SearchPageObject.clickDeleteList();
        SearchPageObject.clickOk();

        SearchPageObject.waitForReadingListItemNotPresent(listName);
    }
}
