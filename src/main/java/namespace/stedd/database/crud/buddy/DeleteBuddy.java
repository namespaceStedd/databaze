package namespace.stedd.database.crud.buddy;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.data.Converter;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Приятель по формированию запроса на удаление данных из таблицы.
 * @author Namespace Stedd
 */
public class DeleteBuddy extends EveryBuddy {

    private ArrayList<Field> keys;   /// Список ключей обновления таблицы
    private Boolean crosshair;   /// Определение конъюнкции и дизъюнкции данных, Null или False - дизъюнкция, True - конъюнкция

    /**
     * Создание приятеля на удаление данных из таблицы.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, из которой удаляются данные
     */
    public DeleteBuddy(DatabaseManagementSystem database, String table) {
        this.database = database;
        this.table = table;
        this.keys = new ArrayList<>();
    }

    /**
     * Создание приятеля на удаление данных из таблицы.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, из которой удаляются данные
     * @param crosshair ключ связывания ключей обновления
     * @param keys список ключей обновления таблицы
     */
    public DeleteBuddy(DatabaseManagementSystem database, String table, Boolean crosshair, Field... keys) {
        this.database = database;
        this.table = table;
        this.crosshair = crosshair;
        this.keys = Converter.toList(keys, Field.class);
    }

    /**
     * Получение ключей удаления таблицы.
     * @author Namespace Stedd
     * @return ключи удаления таблицы
     */
    public ArrayList<Field> keys() {
        return this.verifyFields(this.keys);
    }

    /**
     * Определение ключей удаления таблицы.
     * @author Namespace Stedd
     * @param keys ключи удаления таблицы
     */
    public void defineKeys(ArrayList<Field> keys) {
        this.keys = this.verifyFields(keys);
    }

    /**
     * Добавление ключа удаления таблицы к существующим.
     * @author Namespace Stedd
     * @param key добавляемый ключ
     */
    public void addKey(Field key) {
        this.keys.add(key);
    }

    /**
     * Получение ключа связывания ключей удаления.
     * @author Namespace Stedd
     * @return ключ связывания ключей удаления
     */
    public String crosshairParameter() {
        return this.crosshair == null || !this.crosshair ? " OR " : " AND ";
    }
}
