package tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.closeWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.MainPage;
import pages.SearchResultsPage;

abstract class BaseTest {
    MainPage mainPage;
    SearchResultsPage searchResultsPage;

    @BeforeMethod
    @Step("Открыть браузер")
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080"; // открытие браузера в полноэкранном режиме
        Configuration.pageLoadTimeout = 70000;
        Configuration.timeout = 60000;
        mainPage = new MainPage();
        searchResultsPage = new SearchResultsPage();
    }

    @AfterMethod
    @Step("Очистить Куки, локальное хранилище и закрыть браузер")
    public void tearDown() {
        clearBrowserCookies();
        clearBrowserLocalStorage();
        closeWebDriver();
    }
}