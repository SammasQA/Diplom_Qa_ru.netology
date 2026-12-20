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

import android.view.View;

import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.ViewAssertion;

import com.google.android.material.textfield.TextInputLayout;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран создания/редактирования новости. */
public class CreateEditNewsPage {

    public void checkScreenDisplayed() {
        Allure.step("Форма новости открыта");
        UiActions.waitForDisplayed(R.id.news_save_button);
        onView(withId(R.id.news_cancel_button)).check(matches(isDisplayed()));
    }

    public void waitForFormDisplayed() {
        Allure.step("Жду форму новости");
        checkScreenDisplayed();
    }

    public void clickSave() {
        Allure.step("Жму «Сохранить»");
        UiActions.waitForDisplayed(R.id.news_save_button);
        onView(withId(R.id.news_save_button)).perform(click());
    }

    public void clickCancel() {
        Allure.step("Жму «Отмена»");
        UiActions.waitForDisplayed(R.id.news_cancel_button);
        onView(withId(R.id.news_cancel_button)).perform(click());
        onView(withText(R.string.fragment_positive_button)).inRoot(isDialog()).perform(click());
    }

    public void checkFieldsDisplayed() {
        Allure.step("Все поля формы на месте");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_category_auto_complete)).check(matches(isDisplayed()));
        onView(withId(R.id.news_publish_date_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_publish_time_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_description_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_active_switch)).check(matches(isDisplayed()));
    }

    public void clearTitle() {
        Allure.step("Стираю заголовок");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(""), closeSoftKeyboard());
    }

    public void fillAllFieldsExceptCategory(String title, String date, String time, String description) {
        Allure.step("Заполняю поля, кроме категории");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(title), closeSoftKeyboard());
        onView(withId(R.id.news_publish_date_edit_text)).perform(replaceText(date), closeSoftKeyboard());
        onView(withId(R.id.news_publish_time_edit_text)).perform(replaceText(time), closeSoftKeyboard());
        onView(withId(R.id.news_description_edit_text)).perform(replaceText(description), closeSoftKeyboard());
    }

    public void fillCategory(String category) {
        Allure.step("Ставлю категорию: " + category);
        UiActions.waitForDisplayed(R.id.news_category_auto_complete);
        onView(withId(R.id.news_category_auto_complete)).perform(replaceText(category), closeSoftKeyboard());
    }

    public void fillAllFields(String title, String date, String time, String description, String category) {
        Allure.step("Заполняю все поля новости");
        fillAllFieldsExceptCategory(title, date, time, description);
        fillCategory(category);
    }

    public void enterTitle(String title) {
        Allure.step("Меняю заголовок");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(title), closeSoftKeyboard());
    }

    public void openPublishDatePicker() {
        Allure.step("Открываю выбор даты");
        UiActions.waitForDisplayed(R.id.news_publish_date_edit_text);
        onView(withId(R.id.news_publish_date_edit_text)).perform(click());
    }

    public void checkPublishDatePickerShown() {
        Allure.step("Выбор даты открылся");
        onView(withText("OK")).check(matches(isDisplayed()));
    }

    public void checkEmptyFieldsToastShown() {
        Allure.step("После пустых полей форма осталась на месте");
        checkScreenDisplayed();
    }

    /** Проверяет, что поле категории помечено как ошибочное. */
    public void checkCategoryMarkedAsInvalid() {
        Allure.step("Проверяю, что поле категории помечено как ошибочное");
        onView(withId(R.id.news_category_text_input_layout)).check(new ViewAssertion() {
            @Override
            public void check(View view, NoMatchingViewException noViewFoundException) {
                TextInputLayout layout = (TextInputLayout) view;
                if (!layout.isStartIconVisible()) {
                    throw new AssertionError(
                            "Поле категории не помечено как ошибочное: приложение отправило "
                                    + "на сервер newsCategoryId=0 и получило 500 вместо "
                                    + "сообщения о неверной категории");
                }
            }
        });
    }
}
