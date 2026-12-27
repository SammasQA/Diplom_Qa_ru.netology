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

/** Тесты авторизации: TC-01 … TC-04. */
@Epic("Авторизация")
@Feature("Авторизация")
@Story("Вход и выход из профиля")
public class AuthTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();

    @Override
    protected void prepareState() {
        ensureLoggedOut();
    }

    @Test
    @DisplayName("TC-01. Вход с корректными данными login2/password2")
    @Description("TC-01. Вход с корректными данными login2/password2")
    public void loginWithValidCredentials() {
        waitForLoad();
        authPage.checkScreenDisplayed();

        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());

        waitForScreen();
        mainPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-02. Вход с пустыми полями (негативный)")
    @Description("TC-02. Вход с пустыми полями (негативный)")
    public void loginWithEmptyFields() {
        waitForLoad();
        authPage.checkScreenDisplayed();

        authPage.clickSignIn();

        waitForScreen();
        authPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-03. Вход с неверными данными (негативный)")
    @Description("TC-03. Вход с неверными данными (негативный)")
    public void loginWithInvalidCredentials() {
        waitForLoad();
        authPage.checkScreenDisplayed();

        authPage.login(TestData.INVALID_LOGIN, TestData.INVALID_PASSWORD);

        waitForScreen();
        authPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-04. Выход из профиля")
    @Description("TC-04. Выход из профиля")
    public void logout() {
        waitForLoad();
        authPage.checkScreenDisplayed();

        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.checkScreenDisplayed();

        mainPage.clickLogout();
        waitForScreen();

        authPage.checkScreenDisplayedOutsidePopup();
    }
}