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

/** Тесты контрольной панели новостей: TC-21 … TC-27. */
@Epic("Контрольная панель новостей")
@Feature("Контрольная панель новостей")
@Story("Управление новостями администратором")
public class ControlPanelTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();
    private final MainPage mainPage = new MainPage();
    private final NewsPage newsPage = new NewsPage();
    private final ControlPanelPage controlPanelPage = new ControlPanelPage();
    private final CreateEditNewsPage createEditNewsPage = new CreateEditNewsPage();

    private void openControlPanel() {
        waitForLoad();
        authPage.login(TestData.getValidLogin(), TestData.getValidPassword());
        waitForScreen();
        mainPage.openAllNews();
        waitForScreen();
        newsPage.openControlPanel();
        waitForScreen();
    }

    @Test
    @DisplayName("TC-21. Открытие контрольной панели")
    @Description("TC-21. Открытие контрольной панели")
    public void controlPanelOpened() {
        openControlPanel();
        controlPanelPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-22. Сортировка новостей в контрольной панели")
    @Description("TC-22. Сортировка новостей в контрольной панели")
    public void sortNewsInControlPanel() {
        openControlPanel();
        controlPanelPage.checkScreenDisplayed();
        controlPanelPage.clickSort();
        waitForScreen();
        controlPanelPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-23. Отображение данных в панели (статусы, автор, даты)")
    @Description("TC-23. Отображение данных в панели (статусы, автор, даты)")
    public void controlPanelShowsNewsData() {
        openControlPanel();
        controlPanelPage.checkScreenDisplayed();
        controlPanelPage.checkNewsItemFieldsDisplayed();
    }

    @Test
    @DisplayName("TC-24. Создание новости (открытие формы создания)")
    @Description("TC-24. Создание новости (открытие формы создания)")
    public void createNewsOpensForm() {
        openControlPanel();
        controlPanelPage.addNews();
        waitForScreen();
        createEditNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-25. Редактирование новости (открытие формы редактирования)")
    @Description("TC-25. Редактирование новости (открытие формы редактирования)")
    public void editNewsOpensForm() {
        openControlPanel();
        controlPanelPage.openEditFirstNews();
        waitForScreen();
        createEditNewsPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-26. Удаление новости с подтверждением")
    @Description("TC-26. Удаление новости с подтверждением")
    public void deleteNewsWithConfirmation() {
        openControlPanel();
        controlPanelPage.clickDeleteFirstNews();
        waitForScreen();
        controlPanelPage.confirmDelete();
        waitForScreen();
        controlPanelPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-27. Отмена удаления новости")
    @Description("TC-27. Отмена удаления новости")
    public void cancelDeleteKeepsNews() {
        openControlPanel();
        controlPanelPage.clickDeleteFirstNews();
        waitForScreen();
        controlPanelPage.cancelDelete();
        waitForScreen();
        controlPanelPage.checkScreenDisplayed();
    }

    @Test
    @DisplayName("TC-36. Удаление новости, закрытие диалога системной кнопкой «назад» (негативный)")
    @Description("TC-36. Удаление новости, закрытие диалога системной кнопкой «назад» (негативный)")
    public void cancelDeleteWithBackButton() {
        openControlPanel();
        controlPanelPage.clickDeleteFirstNews();
        waitForScreen();
        controlPanelPage.closeDeleteDialogWithBackButton();
        waitForScreen();
        // Диалог закрыт без удаления — контрольная панель остаётся видимой.
        controlPanelPage.checkScreenDisplayed();
    }
}