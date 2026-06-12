package namespace.stedd.database;

import namespace.stedd.data.Converter;
import namespace.stedd.data.cincout.OutputSystem;
import namespace.stedd.database.logic.OrderBy;
import namespace.stedd.database.logic.Where;
import namespace.stedd.database.rule.FilterKeyPair;

import javax.sql.DataSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Центр управления взаимодействием с базой данных.
 * @author Namespace Stedd
 */
public class Database {

    /**
     * Фабрика соединений с источником данных.
     */
    private final DataSource dataSource;

    /**
     * Система вывода информации.
     */
    private final OutputSystem outputSystem;

    /**
     * Создание центра взаимодействия с базой данных.
     * @author Namespace Stedd
     * @param dataSource фабрика соединений с источником данных
     */
    public Database(DataSource dataSource) {
        this.dataSource = dataSource;
        this.outputSystem = OutputSystem.EMPTY;
    }

    /**
     * Создание центра взаимодействия с базой данных.
     * @author Namespace Stedd
     * @param dataSource фабрика соединений с источником данных
     * @param outputSystem система вывода информации
     */
    public Database(DataSource dataSource, OutputSystem outputSystem) {
        this.dataSource = dataSource;
        this.outputSystem = outputSystem;
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, FilterKeyPair... where) {
        return this.select(tableClass, "", where);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, Where.Builder where) {
        return this.select(tableClass, where.build(), "");
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param order порядок сортировки
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, OrderBy.Builder order) {
        return this.select(tableClass, "", order.build());
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param limit устанавливаемое ограничение выборки строк
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, long limit) {
        return this.select(tableClass, "", "", limit);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, Where.Builder where, OrderBy.Builder order) {
        return this.select(tableClass, where.build(), order.build());
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param limit устанавливаемое ограничение выборки строк
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, Where.Builder where, long limit) {
        return this.select(tableClass, where.build(), "", limit);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param order порядок сортировки
     * @param limit устанавливаемое ограничение выборки строк
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, OrderBy.Builder order, long limit) {
        return this.select(tableClass, "", order.build(), limit);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, Where.Builder where, String order) {
        return this.select(tableClass, where.build(), order);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, String where, OrderBy.Builder order) {
        return this.select(tableClass, where, order.build());
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, String where, String order) {
        return this.select(tableClass, where, order, Long.MAX_VALUE);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @param limit устанавливаемое ограничение выборки строк
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, Where.Builder where, OrderBy.Builder order, long limit) {
        return this.select(tableClass, where.build(), order.build(), limit);
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param where условия фильтрации данных
     * @param order порядок сортировки
     * @param limit устанавливаемое ограничение выборки строк
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, String where, String order, long limit) {
        // String query = classicEntity.getClassicSelectQuery();
        List<T> data = new ArrayList<>();
        try {
            // Получение запроса по выборке данных по умолчанию
            Method selectQueryGetter = tableClass.getDeclaredMethod("getClassicSelectQuery");
            selectQueryGetter.setAccessible(true);
            String selectQuery = (String) selectQueryGetter.invoke(null);
            // String selectQuery = T.getClassicSelectQuery();
            // Добавление условий выборки
            if (Converter.notNullStatus(where)) {
                selectQuery = selectQuery.replace(";", " " + where + ";");
            }
            System.out.println("DEBUG SELECT: " + selectQuery);
            // Добавление сортировки
            if (Converter.notNullStatus(order)) {
                selectQuery = selectQuery.replace(";", " " + order + ";");
            }
            System.out.println("DEBUG SELECT-2: " + selectQuery);
            // Установка ограничений
            if (limit >= 0) {
                selectQuery = selectQuery.replace(";", " LIMIT " + limit + ";");
            }
            System.out.println("DEBUG SELECT+2: " + selectQuery);
            // Перебор полученных значений
            for (Map<String, Object> row : this.select(selectQuery)) {
                T t = T.getFromDatabaseRow(row, tableClass);
                data.add(t);
            }
        }
        catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException exception) {
            this.outputSystem.except(exception);
            data = new ArrayList<>();
        }
        return data;
    }

    /**
     * Получение данных из определённой таблицы по сущности.
     * @author Namespace Stedd
     * @param tableClass класс таблицы
     * @param order порядок сортировки
     * @param where условия фильтрации данных
     * @return сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public <T extends ClassicEntity> List<T> select(Class<T> tableClass, String order, FilterKeyPair... where) {
        return this.select(tableClass, order, FilterKeyPair.getWhereCondition(where));
    }

    /**
     * Получение данных из определённой таблицы по запросу.
     * @author Namespace Stedd
     * @param query запрос по получению данных
     * @return данные таблицы по запросу
     */
    public List<Map<String, Object>> select(String query) {
        // Если по ошибке пришёл NULL, обрабатываем...
        if (!Converter.notNullStatus(query)) {
            return new ArrayList<>();
        }
        List<Map<String, Object>> data = new ArrayList<>();
        try (Connection connection = this.dataSource.getConnection(); Statement statement = connection.createStatement()) {
            // Набор данных по запросу
            ResultSet resultSet = statement.executeQuery(query);
            // Извлечение метадаты
            ResultSetMetaData metaData = resultSet.getMetaData();
            // Пока есть строки
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= metaData.getColumnCount(); i++) {
                    row.put(metaData.getColumnName(i), resultSet.getObject(i));
                }
                data.add(row);
            }
            connection.close();
        }
        catch (SQLException | NullPointerException exception) {
            this.outputSystem.except(exception);
            data = new ArrayList<>();
        }
        return data;
    }

    /**
     * Выполнение запроса по добавлению данных.
     * @author Namespace Stedd
     * @param entity программная сущность таблицы
     * @param updateOnConflict возможность попытки обновления данных при конфликте ключей
     * @return результат выполнения
     */
    public boolean insert(ClassicEntity entity, boolean updateOnConflict) {
        return entity != null && this.insert(updateOnConflict ?
                entity.getClassicInsertOrUpdateQuery() :
                entity.getClassicInsertQuery());
    }

    /**
     * Выполнение запроса по добавлению данных.
     * @author Namespace Stedd
     * @param query выполняемый запрос
     * @return результат выполнения
     */
    public boolean insert(String query) {
        return this.execute(query);
    }

    /**
     * Выполнение запроса по обновлению данных.
     * @author Namespace Stedd
     * @param entity программная сущность таблицы
     * @return результат выполнения
     */
    public boolean update(ClassicEntity entity) {
        return entity != null && this.update(entity.getClassicUpdateQuery());
    }

    /**
     * Выполнение запроса по обновлению данных.
     * @author Namespace Stedd
     * @param query выполняемый запрос
     * @return результат выполнения
     */
    public boolean update(String query) {
        return this.execute(query);
    }

    /**
     * Выполнение запроса по удалению данных.
     * @author Namespace Stedd
     * @param entity программная сущность таблицы
     * @return результат выполнения
     */
    public boolean delete(ClassicEntity entity) {
        return entity != null && this.delete(entity.getClassicDeleteQuery());
    }

    /**
     * Выполнение запроса по удалению данных.
     * @author Namespace Stedd
     * @param query выполняемый запрос
     * @return результат выполнения
     */
    public boolean delete(String query) {
        return this.execute(query);
    }

    /**
     * Выполнение запроса по добавлению / обновлению / удалению данных.
     * @author Namespace Stedd
     * @param query выполняемый запрос
     * @return результат выполнения
     */
    public boolean execute(String query) {
        try (Connection connection = this.dataSource.getConnection(); Statement statement = connection.createStatement()) {
            // TODO: В зависимости от СУБД
            statement.execute("BEGIN TRANSACTION;");
            boolean executed = statement.executeUpdate(query) > 0;
            statement.execute(executed ? "COMMIT TRANSACTION;" : "ROLLBACK TRANSACTION;");
            return executed;
        }
        catch (SQLException | NullPointerException exception) {
            this.outputSystem.except(exception);
            this.outputSystem.write("Rollback: " + this.rollbackTransaction());;
            return false;
        }
    }

    /**
     * Прерывание текущей транзакции.
     * @author Namespace Stedd
     * @return результат прерывания
     */
    public boolean rollbackTransaction() {
        try (Connection connection = this.dataSource.getConnection(); Statement statement = connection.createStatement()) {
            statement.execute("ROLLBACK TRANSACTION;");
            return true;
        }
        catch (SQLException | NullPointerException exception) {
            this.outputSystem.except(exception);
            return false;
        }
    }

}
