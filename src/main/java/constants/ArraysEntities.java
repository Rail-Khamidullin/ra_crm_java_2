package constants;

import pages.supportPages.EntityAndDescription;
import static pages.supportPages.EntityAndDescription.*;


public class ArraysEntities {
    // массив с сущностями раздела "Сервисы"
    public static EntityAndDescription[] serviceEntities = {TRADE_IN, SBERCITY_PLUS, SCORING, INFOMETRICS};

    // массив с блоками сущности "Заселение"
    public static String[] tabsSettlements = {"Заселение", "Шахматка", "График дежурств", "Календарь"};

    // массив с блоками сущности "Инфометрика"
    public static String[] tabsInfometrics = {"CSI Ипотека", "CSI ОП", "CSI КЦ", "NPS ДДУ", "NPS ручной опрос"};

    // массив с блоками сущности "Импорт ОН""
    public static String[] tabsImport = {"Импорт ОН", "Отложенный импорт", "Планировки", "Планировки этажей", "История изменений"};

    // массив с блоками сущности "Календарь"
    public static String[] tabsCalendar = {"Календарь", "График дежурств", "Занятость переговорных"};

    // массив кнопок в созданном деле
    public static String[] meetingButton = {"Отменить", "Завершить", "Клиент в офисе", "Редактировать", "Комментарии", "Удалить"};

    // массив кнопок в созданном деле
    public static String[] tabsNotifications = {"Уведомления", "Интеграционные уведомления"};
}
