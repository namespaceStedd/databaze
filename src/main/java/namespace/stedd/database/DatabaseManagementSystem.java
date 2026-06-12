package namespace.stedd.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

/**
 * Перечисление существующих СУБД.
 * @author Namespace Stedd
 */
public enum DatabaseManagementSystem {

    // TODO: Оперировать ключевыми словами через интерфейсы
    // TODO: Прописать пользователя MySQL по умолчанию!

    MySQL("jdbc:mysql://", 3306, "", "", ""),   // MySQL СУБД
    PostgreSQL("jdbc:postgresql://", 5432, "postgres", "postgres", "org.postgresql.Driver"),   // PostgreSQL СУБД
    ;

    private final String prefix;   // Префикс подключения
    private final int port;   // Порт по умолчанию
    private final String user;   // Пользователь по умолчанию
    private final String database;   // База данных по умолчанию
    private final String driver;   // Драйвер базы данных

    /**
     * Создание системы управления базой данных.
     * @author Namespace Stedd
     * @param prefix префикс подключения
     * @param port порт по умолчанию
     * @param user пользователь по умолчанию
     * @param database база данных по умолчанию
     * @param driver драйвер базы данных
     */
    DatabaseManagementSystem(String prefix, int port, String user, String database, String driver) {
        this.prefix = prefix;
        this.port = port;
        this.user = user;
        this.database = database;
        this.driver = driver;
    }

    /**
     * Получение префикса подключения.
     * @author Namespace Stedd
     * @return префикс подключения
     */
    public String getPrefix() {
        return this.prefix;
    }

    /**
     * Получение порта по умолчанию.
     * @author Namespace Stedd
     * @return порт по умолчанию
     */
    public int getPort() {
        return this.port;
    }

    /**
     * Получение пользователя по умолчанию.
     * @author Namespace Stedd
     * @return пользователь по умолчанию
     */
    public String getUser() {
        return this.user;
    }

    /**
     * Получение базы данных по умолчанию.
     * @author Namespace Stedd
     * @return база данных по умолчанию
     */
    public String getDatabase() {
        return this.database;
    }

    /**
     * Получение драйвера базы данных.
     * @author Namespace Stedd
     * @return драйвер базы данных
     */
    public String getDriver() {
        return this.driver;
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource() {
        return this.getDataSource("localhost", this.port, this.user, "", this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address) {
        return this.getDataSource(address, this.port, this.user, "", this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param port порт базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, int port) {
        return this.getDataSource(address, port, this.user, "", this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param user пользователь базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, String user) {
        return this.getDataSource(address, this.port, user, "", this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param port порт базы данных
     * @param user пользователь базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, int port, String user) {
        return this.getDataSource(address, port, user, "", this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param user пользователь базы данных
     * @param database название базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, String user, String database) {
        return this.getDataSource(address, this.port, user, "", database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param user пользователь базы данных
     * @param password пароль пользователя базы данных
     * @param database название базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, String user, String password, String database) {
        return this.getDataSource(address, this.port, user, password, database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param port порт базы данных
     * @param user пользователь базы данных
     * @param password пароль пользователя базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, int port, String user, String password) {
        return this.getDataSource(address, port, user, password, this.database);
    }

    /**
     * Получение фабрики соединений с источником данных.
     * @author Namespace Stedd
     * @param address IP-адрес базы данных
     * @param port порт базы данных
     * @param user пользователь базы данных
     * @param password пароль пользователя базы данных
     * @param database название базы данных
     * @return фабрика соединений с источником данных
     */
    public DataSource getDataSource(String address, int port, String user, String password, String database) {
        // Hikari настройка
        HikariConfig configuration = new HikariConfig();
        configuration.setDriverClassName(this.driver);
        configuration.setJdbcUrl(this.prefix + address + ":" + port + "/" + database);
        configuration.setUsername(user);
        configuration.setPassword(password);

        // Настройки пула
        configuration.setMaximumPoolSize(20);   // Максимальное количество соединений в пуле подключений
        configuration.setMinimumIdle(5);   // Минимальное количество ожидающих соединений
        configuration.setIdleTimeout(5 * 60 * 1000);   // Максимальное Время ожидающего соединения
        configuration.setConnectionTimeout(20 * 1000);   // Максимальное Время ожидания подключения
        configuration.setMaxLifetime(20 * 60 * 1000);   // Максимальное Время соединения

        // Оптимизация производительности
        configuration.setLeakDetectionThreshold(60 * 1000);   // Максимальное Время нахождения соединения вне пула
        configuration.addDataSourceProperty("cachePrepStmts", true);   // Кеширование подготовленных SQL-запросов
        configuration.addDataSourceProperty("prepStmtCacheSize", 250);   // Размер пула соединений
        configuration.addDataSourceProperty("prepStmtCacheSqlLimit", 2048);   // Максимальный размер одного утверждения
        // TODO: In Property Keys?

        // Преобразование настройки в фабрику соединений
        return new HikariDataSource(configuration);
    }

}
