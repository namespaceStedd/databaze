package namespace.stedd.database.connection;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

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
    DatabaseManagementSystem(ManagementSystem dbms, String address, String database, String user, String password) {
        this.dbmsUrl = "jdbc:" + dbms.address() + "://" + address + ":" + dbms.port() + "/" + database;
        HikariConfig databaseConfiguration = new HikariConfig();
        databaseConfiguration.setJdbcUrl(dbmsUrl);
        databaseConfiguration.setUsername(user);
        databaseConfiguration.setPassword(password);
        HikariDataSource dataSource = new HikariDataSource(databaseConfiguration);
        try { this.connection = dataSource.getConnection(); }
        catch (SQLException sqlException) { throw new RuntimeException(sqlException); }
    }

    /**
     * Определение таблиц, существующих в Базе данных.
     * @author Namespace Stedd
     */
    private void defineTables() {
        try {
            ArrayList<Table> tables = new ArrayList<>();

            DatabaseMetaData metaData = this.connection.getMetaData();
            ResultSet query = metaData.getTables(null, null, "%", null);
            while (query.next()) {
                tables.add(new Table(query.getString(3), this.connection));
            }

            this.tables = tables;
        }
        catch (SQLException sqlException) {
            throw new RuntimeException(sqlException);
        }
    }





}
