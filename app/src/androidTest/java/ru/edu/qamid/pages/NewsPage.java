package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Step;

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
        Allure.step("Проверка отображения списка новостей");
        UiActions.waitForDisplayed(R.id.news_list_app_bar);
        onView(withId(R.id.news_list_container)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /** Ожидает появления пустого списка. */
    public void checkEmptyNewsShown() {
        Allure.step("Проверка пустого списка новостей");
        UiActions.waitForDisplayed(R.id.empty_news_list_text_view);
        onView(withId(R.id.news_retry_material_button)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    public void clickRetry() {
        Allure.step("Нажатие кнопки повтора загрузки");
        UiActions.waitForDisplayed(R.id.news_retry_material_button);
        onView(withId(R.id.news_retry_material_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void openControlPanel() {
        Allure.step("Открытие контрольной панели");
        UiActions.waitForDisplayed(R.id.news_edit_button);
        onView(withId(R.id.news_edit_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void openFilter() {
        Allure.step("Открытие фильтра");
        UiActions.waitForDisplayed(R.id.news_filter_button);
        onView(withId(R.id.news_filter_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void clickSort() {
        Allure.step("Нажатие кнопки сортировки");
        UiActions.waitForDisplayed(R.id.news_sort_button);
        onView(withId(R.id.news_sort_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void checkControlsDisplayed() {
        Allure.step("Проверка элементов управления");
        onView(withId(R.id.news_sort_button)).check(matches(isDisplayed()));
        onView(withId(R.id.news_filter_button)).check(matches(isDisplayed()));
        onView(withId(R.id.news_edit_button)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }
}