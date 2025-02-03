package namespace.stedd.database.connection;

/**
 * Перечисление существующих Систем управления Базами данных.
 * @author Namespace Stedd
 */
public enum ManagementSystem {
    MySQL("sqlserver", 3306),   /// MySQL Database
    PostgreSQL("postgresql", 5432);   /// PostgreSQL Database

    private String address;   /// Адрес СУБД
    private int port;   /// Порт СУБД

    /**
     * Создание перечислений поддерживаемых СУБД.
     * @author Namespace Stedd
     * @param address адрес СУБД
     * @param port порт СУБД
     */
    ManagementSystem(String address, int port) {
        this.address = address;
        this.port = port;
    }

    /**
     * Получение адреса СУБД.
     * @author Namespace Stedd
     * @return адрес СУБД
     */
    public String address() {
        return this.address;
    }

    /**
     * Получение порта СУБД.
     * @author Namespace Stedd
     * @return порт СУБД
     */
    public int port() {
        return this.port;
    }

}
