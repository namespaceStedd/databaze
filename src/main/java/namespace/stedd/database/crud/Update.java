package namespace.stedd.database.crud;

import namespace.stedd.database.crud.buddy.UpdateBuddy;
import namespace.stedd.database.crud.component.Source;
import namespace.stedd.database.crud.component.Type;
import namespace.stedd.database.data.Field;

/**
 * Обработка запроса на обновление данных в таблице.
 * @author Namespace Stedd
 */
public class Update extends Crud {

    /**
     * Создание запроса на обновление данных в таблице.
     * @author Namespace Stedd
     * @param update тело запроса
     */
    public Update(UpdateBuddy update) {
        this.type = Type.UPDATE;
        this.source = Source.SET;
        this.table = update.table();
        Field updata = Field.updateEnum(update.values(), update.keys(), update.crosshairParameter());
        this.inserts = updata.value();
        this.filter = updata.name();
    }
}
