package tests;

import io.qameta.allure.Feature;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Feature("Поиск отелей и работа с фильтрами")
public class SearchTest extends BaseTest {
    private Random random = new Random();
    private List<String> cities = Arrays.asList("Даллас", "Сан-Антонио", "Сиэтл", "Атланта", "Эль-Пасо", "Мемфис", "Шарлотт", "Новый Орлеан", "Луисвилл", "Чарльстон", "Панама-Сити-Бич", "Мейкон", "Нэшвилл", "Орландо", "Детройт", "Ричмонд", "Тампа", "Сент-Луис", "Форт-Уэрт", "Канзас-Сити", "Роли", "Индианаполис", "Альбукерке");

    @DataProvider
    public Object[][] goodRaitingHotelsData() {
        return new Object[][]{
                {4, "4 из 5"},
                {5, "5 из 5"}};
    }

    @Test(description = "Проверка рейтинга найденных отелей", dataProvider = "goodRaitingHotelsData")
    public void checkRaitingHotelsTest(int stars, String expectedRatingText) {
        mainPage.openMainPage();
        String randomCity = cities.get(random.nextInt(cities.size()));
        mainPage.enterSearchText(randomCity);
        mainPage.clickSearchButton();
        mainPage.verifyResort(randomCity);
        searchResultsPage.applyRatingFilter(stars);
        searchResultsPage.checkRaiting(expectedRatingText);
    }
}