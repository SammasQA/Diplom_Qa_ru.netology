package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.RootMatchers.isDialog;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.allOf;

import android.view.View;

import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.UiDevice;

import org.hamcrest.Matcher;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Контрольная панель новостей. */
public class ControlPanelPage {

    public void checkScreenDisplayed() {
        Allure.step("Контрольная панель открыта");
        UiActions.waitForDisplayed(R.id.add_news_image_view);
        onView(withText(R.string.news_control_panel)).check(matches(isDisplayed()));
        onView(withId(R.id.news_sort_button)).check(matches(isDisplayed()));
        onView(withId(R.id.news_filter_button)).check(matches(isDisplayed()));
    }

    public void addNews() {
        Allure.step("Кликаю «+» — добавить новость");
        UiActions.waitForDisplayed(R.id.add_news_image_view);
        onView(withId(R.id.add_news_image_view)).perform(click());
    }

    /** Проверяет, что в первой карточке новости есть поля данных (Publication date, Creation date, Author, Active). */
    public void checkNewsItemFieldsDisplayed() {
        Allure.step("У карточки новости на месте все поля");
        Matcher<View> list = withId(R.id.news_list_recycler_view);
        onView(list).check(matches(hasDescendant(allOf(withText(R.string.news_item_publication), isDisplayed()))));
        onView(list).check(matches(hasDescendant(allOf(withText(R.string.news_item_creation), isDisplayed()))));
        onView(list).check(matches(hasDescendant(allOf(withText(R.string.news_item_author), isDisplayed()))));
        onView(list).check(matches(hasDescendant(allOf(withText(R.string.news_item_active), isDisplayed()))));
    }

    /** Проверяет, что в списке панели есть новость с указанным заголовком. */
    public void checkNewsWithTitleDisplayed(String title) {
        Allure.step("Ищу в списке новость «" + title + "»");
        UiActions.waitForDisplayed(R.id.news_list_recycler_view);
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(title))));
        onView(withId(R.id.news_list_recycler_view))
                .check(matches(hasDescendant(allOf(withText(title), isDisplayed()))));
    }

    public void clickSort() {
        Allure.step("Жму сортировку");
        UiActions.waitForDisplayed(R.id.news_sort_button);
        onView(withId(R.id.news_sort_button)).perform(click());
    }

    public void openEditFirstNews() {
        Allure.step("Открываю редактирование первой новости");
        UiActions.waitForDisplayed(R.id.news_list_recycler_view);
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions
                        .actionOnItemAtPosition(0, clickChildView(R.id.news_item_edit_image_view)));
    }

    public void clickDeleteFirstNews() {
        Allure.step("Жму удаление первой новости");
        UiActions.waitForDisplayed(R.id.news_list_recycler_view);
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions
                        .actionOnItemAtPosition(0, clickChildView(R.id.news_item_delete_image_view)));
    }

    public void confirmDelete() {
        Allure.step("Подтверждаю удаление (OK)");
        onView(withText("OK"))
                .inRoot(isDialog())
                .perform(click());
    }

    public void cancelDelete() {
        Allure.step("Отменяю удаление (Cancel)");
        onView(withText("Cancel"))
                .inRoot(isDialog())
                .perform(click());
    }

    /** Закрывает диалог удаления системной кнопкой «назад» (через UiDevice — у диалога свой фокус). */
    public void closeDeleteDialogWithBackButton() {
        Allure.step("Закрываю диалог системным «назад»");
        UiDevice.getInstance(InstrumentationRegistry.getInstrumentation()).pressBack();
    }

    private androidx.test.espresso.ViewAction clickChildView(final int childId) {
        return new androidx.test.espresso.ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return isDisplayed();
            }

            @Override
            public String getDescription() {
                return "клик по дочернему элементу " + childId;
            }

            @Override
            public void perform(androidx.test.espresso.UiController uiController, View view) {
                view.findViewById(childId).performClick();
            }
        };
    }
}
