package namespace.stedd.database.crud.buddy;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.data.Field;
import namespace.stedd.database.data.Table;

import java.util.ArrayList;

/**
 * Приятель по упрощению формирования своих приятелей.
 * @author Namespace Stedd
 */
public class EveryBuddy {
    protected DatabaseManagementSystem database;   /// Текущее соединений с Базой данных
    protected String table;   /// Название таблицы

    /**
     * Получение названия таблицы для выборки данных.
     * @author Namespace Stedd
     * @return название таблицы
     */
    public String table() {
        return this.table;
    }

    /**
     * Проверка существования таблицы, к которой происходят попытки обращения.
     * @author Namespace Stedd
     * @return статус существования
     */
    protected boolean verifyTableName() {
        Table table = findTable();
        if (table != null) return true;
        return false;
    }

    /**
     * Нахождение таблицы по её названию.
     * @author Namespace Stedd
     * @return существующая (или нет) таблица
     */
    private Table findTable() {
        for (Table table : database.tables())
            if (table.name().equals(this.table))
                return table;
        return null;
    }

    /**
     * Получение списка актуальных названий полей таблицы.
     * @author Namespace Stedd
     * @param fields список полей таблицы
     * @return лишённый несуществующих полей список
     */
    protected ArrayList<String> verifyFieldNames(ArrayList<String> fields) {
        for (String field : fields)
            if (!findTable().fields().contains(field))
                fields.remove(field);
        return fields;
    }

    /**
     * Получение списка актуальных полей таблицы.
     * @author Namespace Stedd
     * @param fields список полей таблицы
     * @return лишённый несуществующих полей список
     */
    protected ArrayList<Field> verifyFields(ArrayList<Field> fields) {
        // if (fields == null)
        //     return new ArrayList<>();
        for (Field field : fields)
            if (!findTable().fields().contains(field.name()))
                fields.remove(field);
        return fields;
    }
}
