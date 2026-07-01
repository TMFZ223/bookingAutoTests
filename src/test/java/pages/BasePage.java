package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

abstract class BasePage {
    public static final String BASE_URL = "https://www.booking.com/";
    public static String ARIA_LABEL_PATTERN = "[aria-label='%s']";
    private final SelenideElement closeMenueAccountElement = $(ARIA_LABEL_PATTERN.formatted("Скрыть меню входа в аккаунт."));

    void clickCloseMenueAccount() {
        if (closeMenueAccountElement.exists()) {
            closeMenueAccountElement.shouldBe(Condition.visible).click();
        }
    }
}