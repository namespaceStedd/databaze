package namespace.stedd.database.connection;

/**
 * Перечисление существующих Систем управления Базами данных.
 * @author Namespace Stedd
 */
public enum ManagementSystem {
    MySQL("mysql", 3306, "START TRANSACTION", "COMMIT"),   /// MySQL Database
    PostgreSQL("postgresql", 5432, "BEGIN TRANSACTION", "COMMIT TRANSACTION");   /// PostgreSQL Database

    private final String address;   /// Адрес СУБД
    private final int port;   /// Порт СУБД
    private final String startTransaction;   /// Создание Транзакции
    private final String commitTransaction;   /// Проведение Транзакции

    /**
     * Создание перечислений поддерживаемых СУБД.
     * @author Namespace Stedd
     * @param address адрес СУБД
     * @param port порт СУБД
     * @param startTransaction создание Транзакции
     * @param commitTransaction проведение Транзакции
     */
    ManagementSystem(String address, int port, String startTransaction, String commitTransaction) {
        this.address = address;
        this.port = port;
        this.startTransaction = startTransaction;
        this.commitTransaction = commitTransaction;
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

    /**
     * Получение запроса о начале Транзакции.
     * @author Namespace Stedd
     * @return запрос о начале Транзакции
     */
    public String startTransaction() {
        return this.startTransaction;
    }

    /**
     * Получение запроса о проведении Транзакции.
     * @author Namespace Stedd
     * @return запрос о проведении Транзакции
     */
    public String commitTransaction() {
        return this.commitTransaction;
    }

}
