package ru.edu.qamid.data;

import androidx.test.platform.app.InstrumentationRegistry;

/**
 * Тестовые данные: логин/пароль берутся из instrumentation-аргументов
 * (testLogin / testPassword).
 */
public final class TestData {

    private TestData() {
    }

    public static String getValidLogin() {
        String login = InstrumentationRegistry.getArguments().getString("testLogin");
        return (login != null && !login.isBlank()) ? login : "login2";
    }

    public static String getValidPassword() {
        String password = InstrumentationRegistry.getArguments().getString("testPassword");
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException(
                    "Instrumentation argument testPassword is missing or empty");
        }
        return password;
    }

    public static final String INVALID_LOGIN = "invalid_user_123";

    public static final String INVALID_PASSWORD = "WrongPassword123";

    public static final String EMPTY_LOGIN = " ";

    public static final String EMPTY_PASSWORD = " ";

    public static final long TIMEOUT = 20000L;

    public static final long LOAD_TIMEOUT = 15000L;

    public static final long STARTUP_TIMEOUT = 60000L;
}