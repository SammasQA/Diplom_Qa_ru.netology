package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран списка новостей. */
public class NewsPage {

    public void checkScreenDisplayed() {
        Allure.step("Список новостей открылся");
        UiActions.waitForDisplayed(R.id.news_list_app_bar);
        onView(withId(R.id.news_list_container)).check(matches(isDisplayed()));
    }

    public void checkEmptyNewsShown() {
        Allure.step("Список новостей пуст");
        UiActions.waitForDisplayed(R.id.empty_news_list_text_view);
        onView(withId(R.id.news_retry_material_button)).check(matches(isDisplayed()));
    }

    public void clickRetry() {
        Allure.step("Жму Retry");
        UiActions.waitForDisplayed(R.id.news_retry_material_button);
        onView(withId(R.id.news_retry_material_button)).perform(click());
    }

    public void openControlPanel() {
        Allure.step("Открываю контрольную панель");
        UiActions.waitForDisplayed(R.id.news_edit_button);
        onView(withId(R.id.news_edit_button)).perform(click());
    }

    public void openFilter() {
        Allure.step("Открываю фильтр");
        UiActions.waitForDisplayed(R.id.news_filter_button);
        onView(withId(R.id.news_filter_button)).perform(click());
    }

    public void clickSort() {
        Allure.step("Жму сортировку");
        UiActions.waitForDisplayed(R.id.news_sort_button);
        onView(withId(R.id.news_sort_button)).perform(click());
    }

    public void checkControlsDisplayed() {
        Allure.step("Кнопки сортировки, фильтра и панели видны");
        onView(withId(R.id.news_sort_button)).check(matches(isDisplayed()));
        onView(withId(R.id.news_filter_button)).check(matches(isDisplayed()));
        onView(withId(R.id.news_edit_button)).check(matches(isDisplayed()));
    }
}
