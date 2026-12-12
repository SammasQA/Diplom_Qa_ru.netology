package ru.edu.qamid.tests;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.junit4.DisplayName;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Story;
import org.junit.Ignore;
import org.junit.Test;

import ru.edu.qamid.data.TestData;
import ru.edu.qamid.pages.AuthPage;
import ru.edu.qamid.pages.FilterNewsPage;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.pages.NewsPage;

/** Тесты экрана новостей: TC-11, TC-15, TC-18, TC-19, TC-20. */
@Epic("Новости")
@Feature("Новости")
@Story("Список новостей, фильтр, доступ к панели")
public class NewsTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();
    private final NewsPage newsPage = new NewsPage();
    private final FilterNewsPage filterNewsPage = new FilterNewsPage();

    private void openNews() {
        waitForLoad();
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.openAllNews();
        waitForScreen();
    }

    @Test
    @Ignore("Зависит от данных бэкенда: на общем сервере есть видимая новость, список не пуст. "
            + "Исключён из стабильного прогона, причина описана в Result.md")
    @DisplayName("TC-11. Отображение пустого списка новостей")
    @Description("TC-11. Отображение пустого списка новостей")
    public void emptyNewsListShown() {
        openNews();
        newsPage.checkEmptyNewsShown();
    }

    @Test
    @DisplayName("TC-15. Открытие экрана фильтра новостей")
    @Description("TC-15. Открытие экрана фильтра новостей")
    public void openFilterScreen() {
        openNews();
        newsPage.openFilter();
        waitForScreen();
        filterNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-18. Фильтр с указанной только одной датой (негативный)")
    @Description("TC-18. Фильтр с указанной только одной датой (негативный)")
    public void filterWithSingleDateShowsDialog() {
        openNews();
        newsPage.openFilter();
        waitForScreen();
        filterNewsPage.checkScreenDisplayed();

        filterNewsPage.pickDateStartToday();
        filterNewsPage.clickFilter();
        waitForScreen();
        filterNewsPage.checkWrongPeriodDialog();
    }

    @Test
    @DisplayName("TC-19. Отмена фильтрации (Cancel)")
    @Description("TC-19. Отмена фильтрации (Cancel)")
    public void cancelFilterReturnsToNews() {
        openNews();
        newsPage.openFilter();
        waitForScreen();
        filterNewsPage.checkScreenDisplayed();

        filterNewsPage.clickCancel();
        waitForScreen();

        newsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-20. Фильтр без заполненных полей")
    @Description("TC-20. Фильтр без заполненных полей")
    public void filterWithoutFields() {
        openNews();
        newsPage.openFilter();
        waitForScreen();
        filterNewsPage.checkScreenDisplayed();

        filterNewsPage.clickFilter();
        waitForScreen();

        newsPage.checkScreenDisplayed();
    }
}