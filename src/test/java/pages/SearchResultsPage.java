package pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class SearchResultsPage extends BasePage {
    private final String STARS_FILTER_PATTERN = "//input[@name='class=%s']/following-sibling::label";

    @Step("Применить фильтр рейтинга в звёздах {score}")
    public void applyRatingFilter(int score) {
        clickCloseMenueAccount();
        SelenideElement starsFilter = $x(STARS_FILTER_PATTERN.formatted(score));
        starsFilter.scrollTo().hover()
                                .shouldHave(Condition.visible)
                .click();
        if (!starsFilter.isSelected()) {
            starsFilter.doubleClick();
        }
    }

    @Step("Убедиться, что все отели на странице имеют рейтинг {raitingText}")
    public void CheckRating(String raitingText) {
        clickCloseMenueAccount();
        ElementsCollection elementsRating = $$(ARIA_LABEL_PATTERN.formatted(raitingText));
        elementsRating.shouldHave(CollectionCondition.sizeGreaterThan(0));
        for (SelenideElement element : elementsRating) {
            element.shouldBe(Condition.visible).scrollTo().hover()
                    .shouldHave(Condition.attribute("aria-label", raitingText));
        }
    }
}
