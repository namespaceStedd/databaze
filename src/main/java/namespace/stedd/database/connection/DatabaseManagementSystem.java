package namespace.stedd.database.connection;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import namespace.stedd.database.crud.Crud;
import namespace.stedd.database.crud.Select;
import namespace.stedd.database.crud.buddy.EveryBuddy;
import namespace.stedd.database.data.Table;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Соединение с предпочтительной Базой данных.
 * @author Namespace Stedd
 */
public class DatabaseManagementSystem {

    private String dbmsUrl;   /// Строка соединения с Базой данных
    private Connection connection;   /// Соединение с Базой данных
    private String database;   /// Название Базы данных
    private ArrayList<Table> tables;   /// Таблицы, существующие в Базе данных

    /**
     * Соединение с Базой данных.
     * @author Namespace Stedd
     * @param dbms тип СУБД
     * @param address адрес СУБД
     * @param database название Базы данных
     * @param user пользователь
     * @param password пароль
     */
    public DatabaseManagementSystem(ManagementSystem dbms, String address, String database, String user, String password) {
        this.database = database;
        this.dbmsUrl = "jdbc:" + dbms.address() + "://" + address + ":" + dbms.port() + "/" + database;
        HikariConfig databaseConfiguration = new HikariConfig();
        databaseConfiguration.setJdbcUrl(dbmsUrl);
        databaseConfiguration.setUsername(user);
        databaseConfiguration.setPassword(password);
        HikariDataSource dataSource = new HikariDataSource(databaseConfiguration);
        try { this.connection = dataSource.getConnection(); }
        catch (SQLException sqlException) { throw new RuntimeException(sqlException); }
        defineTables();
    }

    /**
     * Определение таблиц, существующих в Базе данных.
     * @author Namespace Stedd
     */
    private void defineTables() {
        try {
            ArrayList<Table> tables = new ArrayList<>();

            DatabaseMetaData metaData = this.connection.getMetaData();
            ResultSet query = metaData.getTables(this.database, null, "%", null);
            while (query.next()) {
                tables.add(new Table(query.getString(3), this.connection));
                /// System.out.println(tables.get(tables.size() - 1).name());
            }

            this.tables = tables;
        }
        catch (SQLException sqlException) {
            throw new RuntimeException(sqlException);
        }
    }

    /**
     * Получить список существующих таблиц.
     * @author Namespace Stedd
     * @return список таблиц
     */
    public ArrayList<Table> tables() {
        return this.tables;
    }

    /**
     * Выполнение запроса.
     * @author Namespace Stedd
     * @param crud сущность запроса
     * @return успех выполнения запроса
     */
    public boolean executeQuery(Crud crud) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос: " + crud.query() + "\n\n");
        return true;
    }

    /**
     * Выполнение запроса чтения данных.
     * @author Namespace Stedd
     * @param select сущность запроса чтения данных
     * @return успех выполнения запроса
     */
    public boolean select(Select select) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос чтения: " + select.query(select.additions()) + "\n\n");
        return true;
    }

}
