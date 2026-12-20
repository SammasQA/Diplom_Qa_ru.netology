package ru.edu.qamid.pages;
import io.qameta.allure.kotlin.Allure;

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
        Allure.step("Экран «Наша миссия» открылся");
        UiActions.waitForDisplayed(R.id.our_mission_item_list_recycler_view);
        onView(withText("Love is all")).check(matches(isDisplayed()));
    }

    public void openFirstCard() {
        Allure.step("Жму по первой карточке");
        UiActions.waitForDisplayed(R.id.our_mission_item_list_recycler_view);
        onView(withId(R.id.our_mission_item_list_recycler_view)).perform(click());
    }

    public void checkMissionCardDisplayed() {
        Allure.step("Карточка цитаты на месте");
        UiActions.waitForDisplayedText("Love is all");
    }
}
