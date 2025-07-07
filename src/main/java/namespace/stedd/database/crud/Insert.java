package namespace.stedd.database.crud;

import namespace.stedd.database.crud.buddy.InsertBuddy;
import namespace.stedd.database.crud.component.Source;
import namespace.stedd.database.crud.component.Type;
import namespace.stedd.database.data.Field;

/**
 * Обработка запроса на добавление данных в таблицу.
 * @author Namespace Stedd
 */
public class Insert extends Crud {

    // private ArrayList<Field> inserts;   /// Записываемые поля

    /**
     * Создание запроса на добавление данных в таблицу.
     * @author Namespace Stedd
     * @param insert тело запроса
     */
    public Insert(InsertBuddy insert) {
        this.type = Type.INSERT;
        this.source = Source.INTO;
        this.table = insert.table();
        Field fields = Field.insertEnum(insert.values());
        this.inserts = fields.name() + " VALUES " + fields.value();
    }
}
