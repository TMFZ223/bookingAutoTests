package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class MainPage extends BasePage {
    private final SelenideElement cookieDialog = $(ARIA_LABEL_PATTERN.formatted("Изменение настроек cookie-файлов"));
    private final SelenideElement closeCookieElement = $("#onetrust-reject-all-handler");
    private final SelenideElement searchInput = $("[name='ss']"); // Поле для поиска
    private final SelenideElement searchButton = $("[type='submit']"); // Кнопка поиска

    @Step("Открыть страницу {this.BASE_URL}")
    public void openMainPage() {
        Selenide.open(BASE_URL);
    }

    private void closeCookie() {
        if (cookieDialog.exists()) {
            cookieDialog.scrollIntoCenter().click();
            closeCookieElement.shouldBe(Condition.visible).scrollIntoCenter().click();
        }
    }

    @Step("Ввести текст для поиска: {text}")
    public void enterSearchText(String text) {
        clickCloseMenueAccount();
        searchInput.shouldBe(Condition.visible).scrollTo().hover();
        if (text != null && !text.trim().isEmpty()) {
            closeCookie();
            searchInput.setValue(text);
        } else {
            searchInput.clear();
        }
        clickCloseMenueAccount();
        closeCookie();
    }

    @Step("нажать на кнопку Найти")
    public void clickSearchButton() {
        clickCloseMenueAccount();
        searchButton.shouldBe(Condition.visible).scrollTo().hover().click();
        clickCloseMenueAccount();
    }

    @Step("Проверить, содержится ли в поиске {resort}")
    public void verifyResort(String resort) {
        clickCloseMenueAccount();
        searchInput.shouldHave(Condition.value(resort));
        clickCloseMenueAccount();
    }
}