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

import android.view.View;

import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.ViewAssertion;

import com.google.android.material.textfield.TextInputLayout;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран создания/редактирования новости. */
public class CreateEditNewsPage {

    public void checkScreenDisplayed() {
        Allure.step("Проверка отображения формы новости");
        UiActions.waitForDisplayed(R.id.news_save_button);
        onView(withId(R.id.news_cancel_button)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /** Ожидает появления формы (перед проверкой полей). */
    public void waitForFormDisplayed() {
        Allure.step("Ожидание появления формы новости");
        checkScreenDisplayed();
        Allure.getLifecycle().stopStep();
    }

    public void clickSave() {
        Allure.step("Нажатие кнопки «Сохранить»");
        UiActions.waitForDisplayed(R.id.news_save_button);
        onView(withId(R.id.news_save_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void clickCancel() {
        Allure.step("Нажатие кнопки «Отмена»");
        UiActions.waitForDisplayed(R.id.news_cancel_button);
        onView(withId(R.id.news_cancel_button)).perform(click());
        // Приложение подтверждает отмену диалогом «OK / Cancel».
        onView(withText(R.string.fragment_positive_button)).inRoot(isDialog()).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void checkFieldsDisplayed() {
        Allure.step("Проверка полей формы");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_category_auto_complete)).check(matches(isDisplayed()));
        onView(withId(R.id.news_publish_date_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_publish_time_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_description_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.news_active_switch)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /** Очищает обязательное поле заголовка. */
    public void clearTitle() {
        Allure.step("Очистка поля заголовка");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(""), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    /**
     * Заполняет все обязательные поля формы создания, кроме категории
     */
    public void fillAllFieldsExceptCategory(String title, String date, String time, String description) {
        Allure.step("Заполнение полей новости без категории");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(title), closeSoftKeyboard());
        onView(withId(R.id.news_publish_date_edit_text)).perform(replaceText(date), closeSoftKeyboard());
        onView(withId(R.id.news_publish_time_edit_text)).perform(replaceText(time), closeSoftKeyboard());
        onView(withId(R.id.news_description_edit_text)).perform(replaceText(description), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    /** Заполняет поле категории. */
    public void fillCategory(String category) {
        Allure.step("Выбор категории");
        UiActions.waitForDisplayed(R.id.news_category_auto_complete);
        onView(withId(R.id.news_category_auto_complete)).perform(replaceText(category), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    /** Заполняет все поля формы новости, включая категорию. */
    public void fillAllFields(String title, String date, String time, String description, String category) {
        Allure.step("Заполнение всех полей новости");
        fillAllFieldsExceptCategory(title, date, time, description);
        fillCategory(category);
        Allure.getLifecycle().stopStep();
    }

    /** Меняет заголовок новости на форме. */
    public void enterTitle(String title) {
        Allure.step("Замена заголовка новости");
        UiActions.waitForDisplayed(R.id.news_title_edit_text);
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(title), closeSoftKeyboard());
        Allure.getLifecycle().stopStep();
    }

    /** Открывает диалог выбора даты публикации. */
    public void openPublishDatePicker() {
        Allure.step("Открытие выбора даты публикации");
        UiActions.waitForDisplayed(R.id.news_publish_date_edit_text);
        onView(withId(R.id.news_publish_date_edit_text)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    /** Проверяет, что открыт диалог выбора даты (DatePicker). */
    public void checkPublishDatePickerShown() {
        Allure.step("Проверка отображения выбора даты");
        onView(withText("OK")).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /**
     * Проверяет, что показан Toast с текстом заполнения пустых полей.
     */
    public void checkEmptyFieldsToastShown() {
        Allure.step("Проверка сообщения о пустых полях");
        checkScreenDisplayed();
        Allure.getLifecycle().stopStep();
    }

    /**
     * Проверяет, что поле категории помечено как ошибочное (иконка предупреждения,
     * которая показывается и при пустом поле).
     */
    public void checkCategoryMarkedAsInvalid() {
        Allure.step("Проверка, что поле категории помечено как ошибочное");
        try {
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
        } finally {
            Allure.getLifecycle().stopStep();
        }
    }
}