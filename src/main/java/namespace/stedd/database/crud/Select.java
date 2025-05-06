package namespace.stedd.database.crud;

import namespace.stedd.database.crud.buddy.SelectBuddy;
import namespace.stedd.database.crud.component.Source;
import namespace.stedd.database.crud.component.Type;
import namespace.stedd.database.data.Converter;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Обработка запроса на чтение данных из таблицы.
 * @author Namespace Stedd
 */
public class Select extends Crud {

    private String[] additions = new String[0];   /// Дополнительные параметры запроса

    /**
     * Создание запроса на чтение данных из таблицы.
     * @author Namespace Stedd
     * @param select тело запроса
     */
    public Select(SelectBuddy select) {
        this.type = Type.SELECT;
        this.distinct = Converter.toString(select.fields(), ",", "*");
        this.source = Source.FROM;
        this.table = select.table();
        filter(select.parameters(), select.crosshair());
        this.additions = detectAdditions(select.order(), select.count());
    }

    /**
     * Определение фильтра запроса данных.
     * @author Namespace Stedd
     * @param parameters параметры запроса
     * @param crosshair определение Конъюнкции / дизъюнкции данных
     */
    private void filter(ArrayList<Field> parameters, Boolean crosshair) {
        parameters = Field.detectValid(parameters);
        String delimiter = crosshair != null && crosshair ? " AND " : " OR ";
        String filter = Converter.toString(parameters, delimiter, "");
        if (filter != null && !filter.isEmpty())
            this.filter = " WHERE " + filter;
    }

    /**
     * Формирование дополнительных параметров выборки данных.
     * @author Namespace Stedd
     * @param order порядок сортировки данных
     * @param count количество считываемых данных
     * @return список дополнительных параметров
     */
    private String[] detectAdditions(Field order, Integer count) {
        ArrayList<String> additions = new ArrayList<>();
        if (order != null)
            additions = order.detectOrder(additions);
        if (count != null)
            additions.add(" LIMIT " + count);
        return Converter.toArray(additions, String.class);
    }

    /**
     * Получение дополнительных параметров выборки данных.
     * @author Namespace Stedd
     * @return список дополнительных параметров
     */
    public String[] additions() {
        return this.additions;
    }
}
