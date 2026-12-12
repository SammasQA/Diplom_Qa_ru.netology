package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Step;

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
        Allure.step("Проверка отображения главного экрана");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.our_mission_image_button)).check(matches(isDisplayed()));
        onView(withId(R.id.authorization_image_button)).check(matches(isDisplayed()));
        onView(withId(R.id.all_news_text_view)).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    /** Возвращает true, если главный экран уже открыт */
    public boolean isOpened() {
        Allure.step("Проверка, открыт ли главный экран");
        boolean opened;
        try {
            onView(withId(R.id.main_menu_image_button)).check(matches(isDisplayed()));
            opened = true;
        } catch (Throwable ignored) {
            opened = false;
        }
        Allure.getLifecycle().stopStep();
        return opened;
    }

    public void openMainMenu() {
        Allure.step("Открытие главного меню");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.main_menu_image_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void checkMenuMainDisabled() {
        Allure.step("Проверка отключённого пункта Main");
        onView(withText(R.string.main))
                .inRoot(isPlatformPopup())
                .check(matches(new DisabledMenuTitleMatcher(R.string.main)));
        Allure.getLifecycle().stopStep();
    }

    public void openAuthorizationMenu() {
        Allure.step("Открытие меню профиля");
        UiActions.waitForDisplayed(R.id.authorization_image_button);
        onView(withId(R.id.authorization_image_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void clickLogout() {
        Allure.step("Выход из профиля");
        openAuthorizationMenu();
        // Ожидаем появления попап-меню перед кликом по пункту «Log out»
        onView(withText(R.string.log_out))
                .inRoot(isPlatformPopup())
                .perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void openAllNews() {
        Allure.step("Переход в раздел новостей");
        UiActions.waitForDisplayed(R.id.all_news_text_view);
        onView(withId(R.id.all_news_text_view)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void openOurMission() {
        Allure.step("Переход в раздел «Наша миссия»");
        UiActions.waitForDisplayed(R.id.our_mission_image_button);
        onView(withId(R.id.our_mission_image_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void expandNewsBlock() {
        Allure.step("Раскрытие блока новостей");
        UiActions.waitForDisplayed(R.id.expand_material_button);
        onView(withId(R.id.expand_material_button)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void checkNewsBlockExpanded() {
        Allure.step("Проверка раскрытого блока новостей");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.all_news_text_view))
                .check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
        onView(withId(R.id.all_news_cards_block_constraint_layout))
                .check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
        Allure.getLifecycle().stopStep();
    }

    public void checkNewsBlockCollapsed() {
        Allure.step("Проверка свёрнутого блока новостей");
        UiActions.waitForDisplayed(R.id.main_menu_image_button);
        onView(withId(R.id.all_news_text_view))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));
        onView(withId(R.id.all_news_cards_block_constraint_layout))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));
        Allure.getLifecycle().stopStep();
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