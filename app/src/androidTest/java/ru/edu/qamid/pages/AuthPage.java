package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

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
        Allure.step("Экран авторизации на месте");
        UiActions.waitForDisplayed(R.id.login_edit_text);
        onView(withId(R.id.password_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.enter_button)).check(matches(isDisplayed()));
    }

    public boolean isOpened() {
        Allure.step("Проверяю, экран авторизации ли открыт");
        boolean opened;
        try {
            onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
            opened = true;
        } catch (Throwable ignored) {
            opened = false;
        }
        return opened;
    }

    /** Проверяет, что экран авторизации показан в окне приложения, а не в попап-меню. */
    public void checkScreenDisplayedOutsidePopup() {
        Allure.step("Экран авторизации вне попап-меню");
        UiActions.waitForDisplayed(R.id.login_edit_text);
        onView(withId(R.id.login_edit_text))
                .inRoot(not(isPlatformPopup()))
                .check(matches(isDisplayed()));
    }

    public void enterLogin(String login) {
        Allure.step("Ввожу логин");
        onView(withId(R.id.login_edit_text)).perform(replaceText(login), closeSoftKeyboard());
    }

    public void enterPassword(String password) {
        Allure.step("Ввожу пароль");
        onView(withId(R.id.password_edit_text)).perform(replaceText(password), closeSoftKeyboard());
    }

    public void clickSignIn() {
        Allure.step("Кликаю Sign in");
        onView(withId(R.id.enter_button)).perform(click());
    }

    public void login(String login, String password) {
        Allure.step("Логин под " + login);
        checkScreenDisplayed();
        enterLogin(login);
        enterPassword(password);
        clickSignIn();
    }
}
