package namespace.stedd.database.connection;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import namespace.stedd.database.crud.*;
import namespace.stedd.database.data.Converter;
import namespace.stedd.database.data.Table;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Соединение с предпочтительной Базой данных.
 * @author Namespace Stedd
 */
public class DatabaseManagementSystem {

    private ManagementSystem managementSystem;   /// Тип СУБД
    private HikariDataSource dataSource;   /// Управление Базой данных
    private String dbmsUrl;   /// Строка соединения с Базой данных
    private String user;   /// Пользователь Базы данных
    private String password;   /// Пароль пользователя Базы данных
    private Connection connection;   /// Соединение с Базой данных
    private String database;   /// Название Базы данных
    private ArrayList<Table> tables;   /// Таблицы, существующие в Базе данных
    private boolean rollback;   /// Показатель отмены Транзакции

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
        this.managementSystem = dbms;
        this.database = database;
        this.dbmsUrl = "jdbc:" + dbms.address() + "://" + address + ":" + dbms.port() + "/" + database;
        this.user = user;
        this.password = password;
        this.dataSource = configure();
        try { this.connection = this.dataSource.getConnection(); }
        catch (SQLException sqlException) { throw new RuntimeException(sqlException); }
        defineTables();
    }

    /**
     * Получение нового соединения с Базой данных.
     * @author Namespace Stedd
     * @return соединение с Базой данных
     */
    private HikariDataSource configure() {
        HikariConfig databaseConfiguration = new HikariConfig();
        databaseConfiguration.setJdbcUrl(this.dbmsUrl);
        databaseConfiguration.setUsername(this.user);
        databaseConfiguration.setPassword(this.password);
        return new HikariDataSource(databaseConfiguration);
    }

    /**
     * Проверка соединения с Базой данных.
     * @author Namespace Stedd
     */
    private void checkConnection() {
        if (this.dataSource == null || this.dataSource.isClosed() || this.rollback)
            this.dataSource = configure();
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
        // System.out.println("\n\nЗапрос: " + crud.query() + "\n\n");
        this.checkConnection();
        try (Connection connection = this.dataSource.getConnection(); Statement statement = connection.createStatement()) {
            // statement.execute("BEGIN TRANSACTION");
            statement.execute(this.managementSystem.startTransaction());
            boolean queryResult = statement.executeUpdate(crud.query()) > 0;
            // statement.execute("COMMIT TRANSACTION");
            statement.execute(this.managementSystem.commitTransaction());
            connection.close();
            return queryResult;
        }
        catch (SQLException exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
            if (exception.getMessage().contains("текущая транзакция прервана")) {
                this.rollback = true;
                return executeQuery(crud);
            }
        }
        return false;
    }

    /**
     * Выполнение запроса чтения данных.
     * @author Namespace Stedd
     * @param select сущность запроса чтения данных
     * @return успех выполнения запроса
     */
    public ArrayList<HashMap<String, Object>> select(Select select) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос чтения: " + select.query(select.additions()) + "\n\n");
        this.checkConnection();
        try (Connection connection = this.dataSource.getConnection(); Statement statement = connection.createStatement()) {
            // statement.execute("BEGIN TRANSACTION");
            statement.execute(this.managementSystem.startTransaction());
            ResultSet queryResult = statement.executeQuery(select.query(select.additions()));
            ArrayList<HashMap<String, Object>> result = Converter.toRows(queryResult);
            // statement.execute("COMMIT TRANSACTION");
            statement.execute(this.managementSystem.commitTransaction());
            connection.close();
            return result;
        }
        catch (SQLException exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
            if (exception.getMessage().contains("текущая транзакция прервана")) {
                this.rollback = true;
                return select(select);
            }
        }
        return new ArrayList<>();
        // return true;
    }

    /**
     * Выполнение запроса записи данных.
     * @author Namespace Stedd
     * @param insert сущность запроса записи данных
     * @return успех выполнения запроса
     */
    public boolean insert(Insert insert) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос записи: " + insert.query() + "\n\n");
        // return true;
        return this.executeQuery(insert);
    }

    /**
     * Выполнение запроса обновления данных.
     * @author Namespace Stedd
     * @param update сущность запроса обновления данных
     * @return успех выполнения запроса
     */
    public boolean update(Update update) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос обновления: " + update.query() + "\n\n");
        // return true;
        return this.executeQuery(update);
    }

    /**
     * Выполнение запроса удаления данных.
     * @author Namespace Stedd
     * @param delete сущность запроса удаления данных
     * @return успех выполнения запроса
     */
    public boolean delete(Delete delete) {
        // TODO: выполнение
        System.out.println("\n\nЗапрос удаления: " + delete.query() + "\n\n");
        // return true;
        return this.executeQuery(delete);
    }

}
