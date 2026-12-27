package ru.edu.qamid.utils;

import android.content.Context;

import androidx.test.espresso.Espresso;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.Condition;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.Until;

import ru.edu.qamid.data.TestData;

/**
 * Вспомогательные операции ожидания для UI-тестов.
 */
public final class UiActions {

    private UiActions() {
    }

    public static void waitForIdle() {
        Espresso.onIdle();
    }

    public static void waitForDisplayed(int viewId) {
        waitForDisplayed(viewId, TestData.TIMEOUT);
    }

    public static void waitForDisplayed(int viewId, long timeoutMs) {
        String resName = resourceName(viewId);
        if (!device().wait(Until.hasObject(By.res(resName)), timeoutMs)) {
            throw new AssertionError("Не дождались элемента " + resName
                    + " за " + timeoutMs + " мс");
        }
    }

    public static int waitForAnyDisplayed(int... viewIds) {
        return waitForAnyDisplayed(TestData.TIMEOUT, viewIds);
    }

    public static int waitForAnyDisplayed(long timeoutMs, int... viewIds) {
        String[] resNames = new String[viewIds.length];
        for (int i = 0; i < viewIds.length; i++) {
            resNames[i] = resourceName(viewIds[i]);
        }
        Integer foundIndex = device().wait(
                (Condition<UiDevice, Integer>) dev -> {
                    for (int i = 0; i < resNames.length; i++) {
                        if (dev.hasObject(By.res(resNames[i]))) {
                            return i;
                        }
                    }
                    return null;
                },
                timeoutMs
        );
        if (foundIndex == null) {
            throw new AssertionError("Не дождались ни одного из экранов "
                    + java.util.Arrays.toString(resNames) + " за " + timeoutMs + " мс");
        }
        return viewIds[foundIndex];
    }

    public static void waitForDisplayedText(String text) {
        waitForDisplayedText(text, TestData.TIMEOUT);
    }

    public static void waitForDisplayedText(String text, long timeoutMs) {
        if (!device().wait(Until.hasObject(By.text(text)), timeoutMs)) {
            throw new AssertionError("Не дождались элемента с текстом \"" + text
                    + "\" за " + timeoutMs + " мс");
        }
    }

    private static UiDevice device() {
        return UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
    }

    private static String resourceName(int viewId) {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        return context.getResources().getResourceName(viewId);
    }
}
