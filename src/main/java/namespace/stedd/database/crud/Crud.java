package namespace.stedd.database.crud;

import namespace.stedd.database.crud.component.Source;
import namespace.stedd.database.crud.component.Type;

/**
 * Класс, являющийся предком для всех CRUD-запросов.
 * @author Namespace Stedd
 */
public class Crud {
    protected Type type = Type.DEFAULT;   /// Тип запроса
    protected String distinct = "";   /// Выбираемые значения
    protected Source source = Source.DEFAULT;   /// Источник данных
    protected String table = "information_schema.tables";   /// Таблица, из которой происходит выборка значений
    protected String inserts = "";   /// Записываемые или обновляемые значения
    protected String filter = "";   /// Фильтрация необходимых данных

    /**
     * Получение сформированного запроса в Базу данных.
     * @author Namespace Stedd
     * @param additions дополнение к запросу, свойственный некоторым типам
     * @return готовый для обработки запрос
     */
    public String query(String... additions) {
        StringBuilder query = new StringBuilder();
        if (!type.equals(Type.DEFAULT)) {
            query.append(type.name())
                    .append(' ')
                    .append(distinct)
                    .append(source.clarify(table))
                    .append(inserts)
                    .append(filter);
            if (additions != null)
                for (String addition : additions)
                    query.append(addition).append(' ');
            query.append(';');
        }
        return query.toString();
    }
}
