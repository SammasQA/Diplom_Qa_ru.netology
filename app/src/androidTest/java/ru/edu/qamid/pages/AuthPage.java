package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Step;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.not;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран авторизации. */
public class AuthPage {

    public void checkScreenDisplayed() {
        Allure.step("Проверка отображения экрана авторизации");
        UiActions.waitForDisplayed(R.id.login_edit_text);
        onView(withId(R.id.password_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.enter_button)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /**
     * Проверяет, что экран авторизации показан в окне приложения,
     * а не в попап-меню профиля (оно остаётся открытым после «Log out»).
     */
    public void checkScreenDisplayedOutsidePopup() {
        Allure.step("Проверка экрана авторизации вне попап-меню");
        UiActions.waitForDisplayed(R.id.login_edit_text);
        onView(withId(R.id.login_edit_text))
                .inRoot(not(isPlatformPopup()))
                .check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    public void enterLogin(String login) {
        Allure.step("Ввод логина");
        onView(withId(R.id.login_edit_text)).perform(replaceText(login), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    public void enterPassword(String password) {
        Allure.step("Ввод пароля");
        onView(withId(R.id.password_edit_text)).perform(replaceText(password), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    public void clickSignIn() {
        Allure.step("Нажатие кнопки «Войти»");
        onView(withId(R.id.enter_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void login(String login, String password) {
        Allure.step("Авторизация с указанными данными");
        // Ждём появления экрана авторизации
        checkScreenDisplayed();
        enterLogin(login);
        enterPassword(password);
        clickSignIn();
        Allure.getLifecycle().stopStep();
    }
}