package pages.supportPages;

import lombok.Getter;

@Getter
public enum EntityAndDescription {
    DASHBOARDS("Дашборды", false, "Создать дашборд", "Выберите дашборд", false),
    MEETINGS("Дела", true, "Создать Дело", "Дела", false),
    CONTACTS("Контакты", true, "Создать Контакт", "Контакты", false),
    INTERESTS("Лиды", true, "Создать Лид", "Лиды", false),
    DEALS("Сделки", true, "", "Сделки", false),
    ADDITIONAL_AGREEMENTS("Доп. соглашения", true, "", "Дополнительные соглашения", false),
    MORTGAGES("Ипотека", true, "Создать Ипотеку", "Ипотека", false),
    SETTLEMENTS("Заселение", true, "", "Заселение", true),
    TRADE_IN("Трейд-ин", true, "", "Трейд-ин", false),
    SBERCITY_PLUS("СберСити+", true, "", "СберСити+", false),
    SCORING("Скоринг", true, "Создать Скоринг", "Скоринг", false),
    INFOMETRICS("Инфометрика", true, "", "CSI Ипотека", true),
    CHECKERBOARD("Каталог", false, "", "Каталог", false),
    IMPORT("Импорт ОН", false, "", "Импорт ОН", true),
    AGREEMENTS("Согласования", true, "", "Согласования", false),
    CALENDAR("Календарь", false, "Создать Дело", "Календарь", true),
    PAYMENTS("Платежи", true, "", "Платежи", false),
    NOTIFICATIONS("Уведомления", true, "Настроить мои уведомления", "Уведомления", true),
    REPORTS("Отчёты", false, "", "Отчёты", false);

    private final String nameEntity;        // название сущности в блоке слева
    private final Boolean tableIsVisible;   // есть ли таблица в сущности
    private final String actionButton;      // кнопка действия в сущности (например "Создать Контакт")
    private final String header;            // заголовок сущности
    private final Boolean tabs;             // есть ли блоки в сущности

    EntityAndDescription(String nameEntity, Boolean tableIsVisible, String actionButton, String header, Boolean tabs) {
        this.nameEntity = nameEntity;
        this.tableIsVisible = tableIsVisible;
        this.actionButton = actionButton;
        this.header = header;
        this.tabs = tabs;
    }

    // Возвращает массив значений для Parameterized.class
    public Object[] getValues() {
        return new Object[]{nameEntity, tableIsVisible, actionButton, header, tabs};
    }
}
