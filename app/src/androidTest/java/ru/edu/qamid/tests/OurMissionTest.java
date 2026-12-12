package ru.edu.qamid.tests;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.junit4.DisplayName;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Story;
import org.junit.Test;

import ru.edu.qamid.data.TestData;
import ru.edu.qamid.pages.AuthPage;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.pages.OurMissionPage;

/** Тесты экрана «Наша миссия»: TC-33 … TC-34. */
@Epic("Наша миссия")
@Feature("Наша миссия")
@Story("Тематические цитаты")
public class OurMissionTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();
    private final OurMissionPage ourMissionPage = new OurMissionPage();

    private void openOurMission() {
        waitForLoad();
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.openOurMission();
        waitForScreen();
    }

    @Test
    @DisplayName("TC-33. Отображение заголовка и списка цитат")
    @Description("TC-33. Отображение заголовка и списка цитат")
    public void missionScreenShown() {
        openOurMission();
        ourMissionPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-34. Раскрытие/сворачивание карточки цитаты")
    @Description("TC-34. Раскрытие/сворачивание карточки цитаты")
    public void expandMissionCard() {
        openOurMission();
        ourMissionPage.openFirstCard();
        waitForScreen();
        ourMissionPage.checkMissionCardDisplayed();
    }
}