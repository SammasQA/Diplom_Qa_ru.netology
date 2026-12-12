package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Step;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.UiActions;

/** Экран «Наша миссия» (тематические цитаты). */
public class OurMissionPage {

    public void checkScreenDisplayed() {
        Allure.step("Проверка отображения экрана «Наша миссия»");
        UiActions.waitForDisplayed(R.id.our_mission_item_list_recycler_view);
        onView(withText("Love is all")).check(matches(isDisplayed()));
        Allure.getLifecycle().stopStep();
    }

    public void openFirstCard() {
        Allure.step("Раскрытие первой карточки цитаты");
        UiActions.waitForDisplayed(R.id.our_mission_item_list_recycler_view);
        onView(withId(R.id.our_mission_item_list_recycler_view)).perform(click());
        Allure.getLifecycle().stopStep();
    }

    public void checkMissionCardDisplayed() {
        Allure.step("Проверка отображения карточки цитаты");
        UiActions.waitForDisplayedText("Love is all");
        Allure.getLifecycle().stopStep();
    }
}