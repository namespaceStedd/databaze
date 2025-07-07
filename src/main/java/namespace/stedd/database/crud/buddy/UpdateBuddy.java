package namespace.stedd.database.crud.buddy;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.data.Converter;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Приятель по формированию запроса на обновление данных в таблице.
 * @author Namespace Stedd
 */
public class UpdateBuddy extends EveryBuddy {
    private ArrayList<Field> values;   /// Список значений, обновляемых в таблице
    private ArrayList<Field> keys;   /// Список ключей обновления таблицы
    private Boolean crosshair;   /// Определение конъюнкции и дизъюнкции данных, Null или False - дизъюнкция, True - конъюнкция

    /**
     * Создание приятеля на обновление данных в таблице.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, в которой обновляются данные
     * @param values обновляемые в таблице значения
     */
    public UpdateBuddy(DatabaseManagementSystem database, String table, ArrayList<Field> values) {
        this.database = database;
        this.table = table;
        this.values = verifyFields(values);
        this.keys = new ArrayList<>();
    }

    /**
     * Создание приятеля на обновление данных в таблице.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, в которой обновляются данные
     * @param crosshair ключ связывания ключей обновления
     * @param values обновляемые в таблице значения
     * @param keys список ключей обновления таблицы
     */
    public UpdateBuddy(DatabaseManagementSystem database, String table, Boolean crosshair, ArrayList<Field> values, Field... keys) {
        this.database = database;
        this.table = table;
        this.crosshair = crosshair;
        this.values = verifyFields(values);
        this.keys = Converter.toList(keys, Field.class);
    }

    /**
     * Получение обновляемых Полей таблицы.
     * @author Namespace Stedd
     * @return обновляемые Поля таблицы
     */
    public ArrayList<Field> values() {
        return this.verifyFields(this.values);
    }

    /**
     * Определение перезаписываемых Полей таблицы.
     * @author Namespace Stedd
     * @param values перезаписываемые Поля таблицы
     */
    public void defineValues(ArrayList<Field> values) {
        this.values = this.verifyFields(values);
    }

    /**
     * Добавление перезаписываемого поля таблицы и его значения к существующим.
     * @author Namespace Stedd
     * @param value добавляемое значение
     */
    public void addValue(Field value) {
        this.values.add(value);
    }

    /**
     * Получение ключей обновления таблицы.
     * @author Namespace Stedd
     * @return ключи обновления таблицы
     */
    public ArrayList<Field> keys() {
        return this.verifyFields(this.keys);
    }

    /**
     * Определение ключей обновления таблицы.
     * @author Namespace Stedd
     * @param keys ключи обновления таблицы
     */
    public void defineKeys(ArrayList<Field> keys) {
        this.keys = this.verifyFields(keys);
    }

    /**
     * Добавление ключа обновления таблицы к существующим.
     * @author Namespace Stedd
     * @param key добавляемый ключ
     */
    public void addKey(Field key) {
        this.keys.add(key);
    }

    /**
     * Получение ключа связывания ключей обновления.
     * @author Namespace Stedd
     * @return ключ связывания ключей обновления
     */
    public String crosshairParameter() {
        return this.crosshair == null || !this.crosshair ? " OR " : " AND ";
    }
}
