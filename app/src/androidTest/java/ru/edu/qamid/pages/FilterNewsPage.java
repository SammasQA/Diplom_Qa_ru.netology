package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Step;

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
        Allure.step("Проверка отображения экрана фильтра");
        UiActions.waitForDisplayed(R.id.filter_news_apply_button);
        onView(withId(R.id.filter_news_cancel_button)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    public void enterDateStart(String date) {
        Allure.step("Ввод начальной даты");
        onView(withId(R.id.filter_news_date_start_edit_text))
                .perform(replaceText(date), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    /**
     * Выбирает дату начала через диалог DatePicker
     */
    public void pickDateStartToday() {
        Allure.step("Выбор сегодняшней даты");
        onView(withId(R.id.filter_news_date_start_edit_text)).perform(click());
        onView(withText("OK")).inRoot(isDialog()).perform(click());
        Allure.getLifecycle().stopStep();
    }

    /** Проверяет диалог «Wrong period». */
    public void checkWrongPeriodDialog() {
        Allure.step("Проверка диалога о неверном периоде");
        onView(withText(R.string.wrong_news_date_period))
                .inRoot(isDialog())
                .check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    public void enterDateEnd(String date) {
        Allure.step("Ввод конечной даты");
        onView(withId(R.id.filter_news_date_end_edit_text))
                .perform(replaceText(date), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    public void clickFilter() {
        Allure.step("Применение фильтра");
        UiActions.waitForDisplayed(R.id.filter_news_apply_button);
        onView(withId(R.id.filter_news_apply_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void clickCancel() {
        Allure.step("Отмена фильтра");
        UiActions.waitForDisplayed(R.id.filter_news_cancel_button);
        onView(withId(R.id.filter_news_cancel_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }
}