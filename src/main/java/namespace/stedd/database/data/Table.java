package namespace.stedd.database.data;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Таблица, существующая в Базе данных.
 * @author Namespace Stedd
 */
public class Table {

    private String name;   /// Название таблицы в Базе данных
    private ArrayList<String> fields;   /// Поля, существующие в Базе данных

    /**
     * Создание таблицы, уже находящейся в Базе данных.
     * @author Namespace Stedd
     * @param name название таблицы
     * @param connection подключение к Базе данных
     */
    public Table(String name, Connection connection) {
        this.name = name;
        this.fields = defineTableFields(connection);
    }

    /**
     * Создание списка полей, находящихся в таблице.
     * @author Namespace Stedd
     * @param connection подключение к Базе данных
     * @return список таблиц, существующих в Базе данных
     */
    private ArrayList<String> defineTableFields(Connection connection) {
        ArrayList<String> tableFields = new ArrayList<>();

        try {
            ResultSet fields = connection.getMetaData().getColumns(null, null, this.name, null);
            while (fields.next()) {
                tableFields.add(fields.getString("COLUMN_NAME"));
                /// System.out.println(" -> " + tableFields.get(tableFields.size() - 1));
            }
        }
        catch (SQLException sqlException) {
            throw new RuntimeException(sqlException);
        }

        return tableFields;
    }

    /**
     * Получить название таблицы.
     * @author Namespace Stedd
     * @return название таблицы
     */
    public String name() {
        return this.name;
    }

    /**
     * Получить список существующих полей таблицы.
     * @author Namespace Stedd
     * @return список полей
     */
    public ArrayList<String> fields() {
        return this.fields;
    }

}
