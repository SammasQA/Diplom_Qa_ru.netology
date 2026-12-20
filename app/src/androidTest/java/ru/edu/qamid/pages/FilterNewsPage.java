package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isDialog;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран фильтра новостей. */
public class FilterNewsPage {

    public void checkScreenDisplayed() {
        Allure.step("Экран фильтра открыт");
        UiActions.waitForDisplayed(R.id.filter_news_apply_button);
        onView(withId(R.id.filter_news_cancel_button)).check(matches(isDisplayed()));
    }

    public void enterDateStart(String date) {
        Allure.step("Ввожу дату «с»: " + date);
        onView(withId(R.id.filter_news_date_start_edit_text))
                .perform(replaceText(date), closeSoftKeyboard());
    }

    public void pickDateStartToday() {
        Allure.step("Беру сегодняшнюю дату через диалог");
        onView(withId(R.id.filter_news_date_start_edit_text)).perform(click());
        onView(withText("OK")).inRoot(isDialog()).perform(click());
    }

    public void checkWrongPeriodDialog() {
        Allure.step("Вижу предупреждение о неверном периоде");
        onView(withText(R.string.wrong_news_date_period))
                .inRoot(isDialog())
                .check(matches(isDisplayed()));
    }

    public void enterDateEnd(String date) {
        Allure.step("Ввожу дату «по»: " + date);
        onView(withId(R.id.filter_news_date_end_edit_text))
                .perform(replaceText(date), closeSoftKeyboard());
    }

    public void clickFilter() {
        Allure.step("Применяю фильтр");
        UiActions.waitForDisplayed(R.id.filter_news_apply_button);
        onView(withId(R.id.filter_news_apply_button)).perform(click());
    }

    public void clickCancel() {
        Allure.step("Закрываю фильтр без применения");
        UiActions.waitForDisplayed(R.id.filter_news_cancel_button);
        onView(withId(R.id.filter_news_cancel_button)).perform(click());
    }
}
