package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.Visibility;

import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;

import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Главный экран после авторизации. */
public class MainPage {

    public void checkScreenDisplayed() {
        Allure.step("Главный экран открыт");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.our_mission_image_button)).check(matches(isDisplayed()));
        onView(withId(R.id.authorization_image_button)).check(matches(isDisplayed()));
        onView(withId(R.id.all_news_text_view)).check(matches(isDisplayed()));
    }

    public boolean isOpened() {
        Allure.step("Проверяю, главный ли экран открыт");
        boolean opened;
        try {
            onView(withId(R.id.main_menu_image_button)).check(matches(isDisplayed()));
            opened = true;
        } catch (Throwable ignored) {
            opened = false;
        }
        return opened;
    }

    public void openMainMenu() {
        Allure.step("Открываю бургер-меню");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.main_menu_image_button)).perform(click());
    }

    public void checkMenuMainDisabled() {
        Allure.step("Пункт Main в меню неактивен");
        onView(withText(R.string.main))
                .inRoot(isPlatformPopup())
                .check(matches(new DisabledMenuTitleMatcher(R.string.main)));
    }

    public void openAuthorizationMenu() {
        Allure.step("Открываю меню профиля");
        UiActions.waitForDisplayed(R.id.authorization_image_button);
        onView(withId(R.id.authorization_image_button)).perform(click());
    }

    public void clickLogout() {
        Allure.step("Выхожу из профиля");
        openAuthorizationMenu();
        onView(withText(R.string.log_out))
                .inRoot(isPlatformPopup())
                .perform(click());
    }

    public void openAllNews() {
        Allure.step("Перехожу в ALL NEWS");
        UiActions.waitForDisplayed(R.id.all_news_text_view);
        onView(withId(R.id.all_news_text_view)).perform(click());
    }

    public void openOurMission() {
        Allure.step("Перехожу в Our Mission");
        UiActions.waitForDisplayed(R.id.our_mission_image_button);
        onView(withId(R.id.our_mission_image_button)).perform(click());
    }

    public void expandNewsBlock() {
        Allure.step("Жму Expand news");
        UiActions.waitForDisplayed(R.id.expand_material_button);
        onView(withId(R.id.expand_material_button)).perform(click());
    }

    public void checkNewsBlockExpanded() {
        Allure.step("Блок новостей раскрыт");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.all_news_text_view))
                .check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
        onView(withId(R.id.all_news_cards_block_constraint_layout))
                .check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
    }

    public void checkNewsBlockCollapsed() {
        Allure.step("Блок новостей свёрнут");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.all_news_text_view))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));
        onView(withId(R.id.all_news_cards_block_constraint_layout))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));
    }

    private static class DisabledMenuTitleMatcher extends TypeSafeMatcher<View> {

        private final int titleRes;

        DisabledMenuTitleMatcher(int titleRes) {
            this.titleRes = titleRes;
        }

        @Override
        public void describeTo(Description description) {
            description.appendText("отключённый пункт меню с текстом ").appendValue(titleRes);
        }

        @Override
        protected boolean matchesSafely(View view) {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            if (textView.getText() == null
                    || !textView.getText().toString().equals(view.getContext().getString(titleRes))) {
                return false;
            }
            ViewParent p = view.getParent();
            while (p instanceof View) {
                if (p.getClass().getSimpleName().contains("MenuItemView")) {
                    try {
                        Object item = p.getClass().getMethod("getItemData").invoke(p);
                        if (item instanceof android.view.MenuItem) {
                            return !((android.view.MenuItem) item).isEnabled();
                        }
                    } catch (Exception ignored) {
                        return false;
                    }
                }
                p = p.getParent();
            }
            return false;
        }
    }
}
