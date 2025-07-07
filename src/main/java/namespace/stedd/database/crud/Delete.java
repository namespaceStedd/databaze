package namespace.stedd.database.crud;

import namespace.stedd.database.crud.buddy.DeleteBuddy;
import namespace.stedd.database.crud.component.Source;
import namespace.stedd.database.crud.component.Type;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Обработка запроса на удаление данных из таблицы.
 * @author Namespace Stedd
 */
public class Delete extends Crud {

    /**
     * Создание запроса на удаление данных из таблицы.
     * @author Namespace Stedd
     * @param delete тело запроса
     */
    public Delete(DeleteBuddy delete) {
        this.type = Type.DELETE;
        this.source = Source.FROM;
        this.table = delete.table();
        Field updata = Field.updateEnum(new ArrayList<>(), delete.keys(), delete.crosshairParameter());
        this.filter = updata.name();
    }
}
