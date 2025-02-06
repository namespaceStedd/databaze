package namespace.stedd.database.crud;

import namespace.stedd.database.crud.buddy.InsertBuddy;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Обработка запроса на добавление данных в таблицу.
 * @author Namespace Stedd
 */
public class Insert extends Crud {

    ArrayList<Field> inserts;   /// Записываемые поля

    /**
     * Создание запроса на добавление данных в таблицу.
     * @author Namespace Stedd
     * @param insert тело запроса
     */
    public Insert(InsertBuddy insert) {
        this.table = insert.table();
        this.inserts = insert.values();
    }
}
