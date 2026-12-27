package ru.edu.qamid.tests;

import androidx.test.core.app.ActivityScenario;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;

import io.qameta.allure.android.rules.ScreenshotRule;
import ru.edu.qamid.R;
import ru.edu.qamid.data.TestData;
import ru.edu.qamid.pages.AuthPage;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.ui.AppActivity;
import ru.edu.qamid.utils.UiActions;

/** Базовый класс для UI-тестов. */
public class BaseTest {

    @Rule
    public final ScreenshotRule screenshotRule = new ScreenshotRule();

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();

    private ActivityScenario<AppActivity> scenario;

    @Before
    public void setUp() {
        closeScenario();
        launchActivity();
        prepareState();
    }

    @After
    public void tearDown() {
        closeScenario();
    }

    protected void prepareState() {
        ensureLoggedIn();
    }

    protected void ensureLoggedIn() {
        if (isMainScreenOpened()) {
            return;
        }
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        UiActions.waitForDisplayed(R.id.main_swipe_refresh, TestData.STARTUP_TIMEOUT);
    }

    protected void ensureLoggedOut() {
        if (!isMainScreenOpened()) {
            return;
        }
        mainPage.clickLogout();
        waitForScreen();
        relaunchFresh();
        UiActions.waitForDisplayed(R.id.login_edit_text, TestData.STARTUP_TIMEOUT);
    }

    private boolean isMainScreenOpened() {
        int openedScreen = UiActions.waitForAnyDisplayed(
                TestData.STARTUP_TIMEOUT,
                R.id.main_swipe_refresh,
                R.id.login_edit_text);
        return openedScreen == R.id.main_swipe_refresh;
    }

    private void launchActivity() {
        scenario = ActivityScenario.launch(AppActivity.class);
        waitForLoad();
    }

    private void closeScenario() {
        try {
            if (scenario != null) {
                scenario.close();
            }
        } catch (Throwable ignored) {
        }
        scenario = null;
    }

    protected void relaunchFresh() {
        closeScenario();
        launchActivity();
    }

    protected void waitForLoad() {
        UiActions.waitForIdle();
    }

    protected void waitForScreen() {
        UiActions.waitForIdle();
    }
}
