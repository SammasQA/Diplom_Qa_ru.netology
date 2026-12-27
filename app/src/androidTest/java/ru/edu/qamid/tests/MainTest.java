package ru.edu.qamid.tests;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.junit4.DisplayName;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Story;
import org.junit.Test;

import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.pages.NewsPage;
import ru.edu.qamid.pages.OurMissionPage;

/** Тесты главного экрана: TC-05 … TC-10. */
@Epic("Главный экран")
@Feature("Главный экран")
@Story("Навигация и меню")
public class MainTest extends BaseTest {

    private final MainPage mainPage = new MainPage();
    private final NewsPage newsPage = new NewsPage();
    private final OurMissionPage ourMissionPage = new OurMissionPage();

    @Test
    @DisplayName("TC-05. Отображение главного экрана после входа")
    @Description("TC-05. Отображение главного экрана после входа")
    public void mainScreenDisplayedAfterLogin() {
        mainPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-06. Переход на экран новостей (ALL NEWS)")
    @Description("TC-06. Переход на экран новостей (ALL NEWS)")
    public void openNewsViaAllNews() {
        mainPage.openAllNews();
        waitForScreen();
        newsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-07. Переход на экран «Наша миссия»")
    @Description("TC-07. Переход на экран «Наша миссия»")
    public void openOurMission() {
        mainPage.openOurMission();
        waitForScreen();
        ourMissionPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-08. Переход в ALL NEWS из блока новостей")
    @Description("TC-08. Переход в ALL NEWS из блока новостей")
    public void openNewsFromNewsBlock() {
        mainPage.openAllNews();
        waitForScreen();
        newsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-09. Пункт Main в меню отключён на главном экране")
    @Description("TC-09. Пункт Main в меню отключён на главном экране")
    public void mainMenuMainDisabled() {
        mainPage.openMainMenu();
        waitForScreen();
        mainPage.checkMenuMainDisabled();
    }

    @Test
    @DisplayName("TC-10. Раскрытие/сворачивание блока новостей на главном")
    @Description("TC-10. Раскрытие/сворачивание блока новостей на главном")
    public void expandNewsBlockOnMain() {
        mainPage.checkNewsBlockExpanded();
        mainPage.expandNewsBlock();
        waitForScreen();
        mainPage.checkNewsBlockCollapsed();
        mainPage.expandNewsBlock();
        waitForScreen();
        mainPage.checkNewsBlockExpanded();
    }
}
