package ru.edu.qamid.tests;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;

import io.qameta.allure.android.rules.ScreenshotRule;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.ui.AppActivity;
import ru.edu.qamid.utils.UiActions;

/**
 * Базовый класс для UI-тестов.
 * <p>
 * Перед каждым тестом очищает сохранённую сессию в SharedPreferences приложения,
 * поэтому каждый тест стартует с экрана авторизации.
 * <p>
 * Тесты запускаются через Test Orchestrator (execution 'ANDROIDX_TEST_ORCHESTRATOR'
 * в app/build.gradle): каждый тест выполняется в отдельном процессе приложения.
 */
public class BaseTest {

    @Rule
    public final ScreenshotRule screenshotRule = new ScreenshotRule();

    private ActivityScenario<AppActivity> scenario;

    @Before
    public void setUp() {
        closeScenario();
        clearAuthSession();
        launchActivity();
        logoutIfNeeded();
    }

    @After
    public void tearDown() {
        closeScenario();
    }

    private void clearAuthSession() {
        Context target = InstrumentationRegistry.getInstrumentation().getTargetContext();
        target.getSharedPreferences("auth", Context.MODE_PRIVATE)
                .edit()
                .clear()
                .commit();
    }

    private void logoutIfNeeded() {
        try {
            if (new MainPage().isOpened()) {
                new MainPage().clickLogout();
                waitForScreen();
                relaunchFresh();
            }
        } catch (Throwable ignored) {
            // если активность ещё не готова или экран другой — пропускаем
        }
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
            // активность уже закрыта — игнорируем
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