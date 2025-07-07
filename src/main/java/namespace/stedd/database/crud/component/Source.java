package namespace.stedd.database.crud.component;

/**
 * Источники данных при запросах в таблицах.
 * @author Namespace Stedd
 */
public enum Source {
    DEFAULT(""),   /// Источник данных по умолчанию
    INTO(" INTO "),   /// Запись источника данных
    SET(" SET "),   /// Обновление источника данных
    FROM(" FROM ");   /// Уточнение источника данных

    private String prefix;   /// Источник данных

    /**
     * Создание источников данных.
     * @author Namespace Stedd
     * @param prefix источник данных
     */
    Source(String prefix) {
        this.prefix = prefix;
    }

    /**
     * Получение уточнения источника данных.
     * @author Namespace Stedd
     * @param table указанные таблицы
     * @return запрос с участием источника
     */
    public String clarify(String table) {
        return switch (this) {
            case DEFAULT -> "";
            case INTO -> INTO.prefix + table;
            case SET -> table + SET.prefix;
            case FROM -> FROM.prefix + table;
        };
    }

    /**
     * Получение уточнения источника данных.
     * @author Namespace Stedd
     * @param tables указанные таблицы
     * @return запрос с участием источника
     */
    public String clarifyOld(String... tables) {
        return switch (this) {
            case DEFAULT, INTO, SET -> "";
            case FROM -> {
                if (tables != null) {
                    StringBuilder data = new StringBuilder();
                    for (String table : tables)
                        if (table != null && !table.isEmpty())
                            data.append(table).append(",");
                    if (data.length() > 2) {
                        int replaceIndex = data.length() - 1;
                        yield FROM.prefix + data.replace(replaceIndex, replaceIndex + 1, " ");
                    }
                }
                yield Source.DEFAULT.prefix;
            }
        };
    }
}
