package namespace.stedd.database.crud.buddy;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Приятель по формированию запроса на запись данных в таблицы.
 * @author Namespace Stedd
 */
public class InsertBuddy extends EveryBuddy {
    private ArrayList<Field> values;   /// Список значений, записываемых в таблицу

    /**
     * Создание приятеля запроса на запись данных в таблицы.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, в которой ищутся данные
     * @param values записываемые в таблицу значения
     */
    public InsertBuddy(DatabaseManagementSystem database, String table, ArrayList<Field> values) {
        this.database = database;
        this.table = table;
        this.values = verifyFields(values);
    }

    /**
     * Получение названия таблицы для записи данных.
     * @author Namespace Stedd
     * @return название таблицы
     */
    public String table() {
        return this.table;
    }

    /**
     * Получение записываемых Полей таблицы.
     * @author Namespace Stedd
     * @return записываемые Поля таблицы
     */
    public ArrayList<Field> values() {
        return this.verifyFields(values);
    }

    /**
     * Определение записываемых Полей таблицы.
     * @author Namespace Stedd
     * @param values записываемые Поля таблицы
     */
    public void defineValues(ArrayList<Field> values) {
        this.values = verifyFields(values);
    }

    /**
     * Добавление записываемого поля таблицы и его значения к существующим.
     * @author Namespace Stedd
     * @param value добавленное значение
     */
    public void addValue(Field value) {
        this.values.add(value);
    }
}
