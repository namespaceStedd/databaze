package namespace.stedd.database.crud.component;

/**
 * Сортировка данных при их выборке из таблицы.
 * @author Namespace Stedd
 */
public enum Order {
    DEFAULT,   /// Без сортировки
    ASC,   /// Сортировка по возрастанию
    DESC;   /// Сортировка по убыванию

    public String clarify(String... columns) {
        return switch (this) {
            case DEFAULT -> "";
            case ASC, DESC -> {
                if (columns != null) {
                    StringBuilder data = new StringBuilder();
                    for (String field : columns)
                        if (field != null && !field.isEmpty())
                            data.append(field).append(",");
                    if (data.length() > 2) {
                        int replaceIndex = data.length() - 1;
                        yield " ORDER BY " + data.replace(replaceIndex, replaceIndex + 1, " ") + this.name();
                    }
                }
                yield "";
            }
        };
    }
}
