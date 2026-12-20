package ru.edu.qamid.tests;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.junit4.DisplayName;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Story;
import org.junit.Test;

import ru.edu.qamid.data.TestData;
import ru.edu.qamid.pages.AuthPage;
import ru.edu.qamid.pages.ControlPanelPage;
import ru.edu.qamid.pages.CreateEditNewsPage;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.pages.NewsPage;

/** Тесты создания/редактирования новости: TC-28 … TC-32. */
@Epic("Создание и редактирование новости")
@Feature("Создание и редактирование новости")
@Story("Форма создания/редактирования, валидация")
public class CreateEditTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();
    private final NewsPage newsPage = new NewsPage();
    private final ControlPanelPage controlPanelPage = new ControlPanelPage();
    private final CreateEditNewsPage createEditNewsPage = new CreateEditNewsPage();

    private void openCreateForm() {
        waitForLoad();
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.openAllNews();
        waitForScreen();
        newsPage.openControlPanel();
        waitForScreen();
        controlPanelPage.addNews();
        waitForScreen();
    }

    private void openEditForm() {
        waitForLoad();
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.openAllNews();
        waitForScreen();
        newsPage.openControlPanel();
        waitForScreen();
        controlPanelPage.openEditFirstNews();
        waitForScreen();
    }

    @Test
    @DisplayName("TC-28. Сохранение новости с пустыми полями (негативный)")
    @Description("TC-28. Сохранение новости с пустыми полями (негативный)")
    public void createWithEmptyFields() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();

        createEditNewsPage.clickSave();
        waitForScreen();

        createEditNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-29. Выбор даты публикации в прошлом (негативный)")
    @Description("TC-29. Выбор даты публикации в прошлом (негативный)")
    public void publishDateInPastNotSelectable() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();

        createEditNewsPage.openPublishDatePicker();
        waitForScreen();

        createEditNewsPage.checkPublishDatePickerShown();
    }

    @Test
    @DisplayName("TC-30. Отмена создания новости")
    @Description("TC-30. Отмена создания новости")
    public void cancelCreateClosesForm() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();

        createEditNewsPage.clickCancel();
        waitForScreen();

        controlPanelPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-31. Отображение переключателя статуса Active/Not active")
    @Description("TC-31. Отображение переключателя статуса Active/Not active")
    public void activeSwitchDisplayed() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();
        createEditNewsPage.checkFieldsDisplayed();
    }

    @Test
    @DisplayName("TC-32. Редактирование новости с пустыми полями (негативный)")
    @Description("TC-32. Редактирование новости с пустыми полями (негативный)")
    public void editWithEmptyFields() {
        openEditForm();
        createEditNewsPage.checkScreenDisplayed();

        createEditNewsPage.clearTitle();
        createEditNewsPage.clickSave();
        waitForScreen();

        createEditNewsPage.checkEmptyFieldsToastShown();
        createEditNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-37. Создание новости без выбора категории (негативный)")
    @Description("TC-37. Создание новости без выбора категории (негативный)")
    public void createNewsWithoutCategory() {
        openCreateForm();
        createEditNewsPage.checkFieldsDisplayed();

        String today = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());
        createEditNewsPage.fillAllFieldsExceptCategory(
                "AUTO_NEG_CATEGORY_" + System.currentTimeMillis(),
                today,
                "10:00",
                "Тестовая новость без категории"
        );
        createEditNewsPage.clickSave();
        waitForScreen();

        createEditNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-38. Создание новости появляется в списке (позитивный)")
    @Description("TC-38. Создание новости появляется в списке (позитивный)")
    public void createNewsAppearsInList() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();

        String title = "AUTO_CREATE_" + System.currentTimeMillis();
        String today = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());
        createEditNewsPage.fillAllFields(
                title,
                today,
                "10:00",
                "Тестовая новость",
                "Объявление"
        );
        createEditNewsPage.clickSave();
        waitForScreen();

        controlPanelPage.checkScreenDisplayed();
        controlPanelPage.checkNewsWithTitleDisplayed(title);
    }

    @Test
    @DisplayName("TC-39. Редактирование новости меняет заголовок (позитивный)")
    @Description("TC-39. Редактирование новости меняет заголовок (позитивный)")
    public void editNewsChangesTitle() {
        openEditForm();
        createEditNewsPage.checkScreenDisplayed();

        String newTitle = "AUTO_EDIT_" + System.currentTimeMillis();
        createEditNewsPage.enterTitle(newTitle);
        createEditNewsPage.clickSave();
        waitForScreen();

        controlPanelPage.checkScreenDisplayed();
        controlPanelPage.checkNewsWithTitleDisplayed(newTitle);
    }

    @Test
    @DisplayName("TC-40. Создание новости с несуществующей категорией (баг)")
    @Description("TC-40. Создание новости с несуществующей категорией: поле категории должно быть помечено как ошибочное, а новость не должна уходить на сервер с newsCategoryId=0")
    public void createNewsWithUnknownCategory() {
        openCreateForm();
        createEditNewsPage.checkScreenDisplayed();

        String title = "AUTO_BAD_CATEGORY_" + System.currentTimeMillis();
        String today = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());
        createEditNewsPage.fillAllFields(
                title,
                today,
                "10:00",
                "Тестовая новость",
                "Несуществующая категория"
        );
        createEditNewsPage.clickSave();
        waitForScreen();

        createEditNewsPage.checkCategoryMarkedAsInvalid();
    }
}