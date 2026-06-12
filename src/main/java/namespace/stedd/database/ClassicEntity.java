package namespace.stedd.database;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import namespace.stedd.data.Converter;
import namespace.stedd.data.type.ExObject;
import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.data.type.ExoField;
import namespace.stedd.data.type.ExoString;
import namespace.stedd.database.adapter.TimeStampAdapter;
import namespace.stedd.database.field.constraints.PrimaryKey;
import namespace.stedd.database.rule.FilterKeyPair;
import namespace.stedd.database.rule.UpdateKeyPair;
import namespace.stedd.runnable.RoadRunner;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Классическая сущность таблицы.
 * @author Namespace Stedd
 */
public class ClassicEntity implements ExObject {

    /**
     * JSON-преобразователь для базы данных.
     */
    public static final Gson databaseJson = Converter.customJson
            .setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE)
            .registerTypeAdapter(LocalDateTime.class, TimeStampAdapter.create())
            .create();

    /**
     * Используемая таблица.
     */
    protected transient String table;

    /**
     * Правило разделения столбцов.
     */
    protected final transient ExoField.Split.Rule selectionRule;

    /**
     * Разделённые поля.
     */
    protected final transient ExoField.Split splitFields;

    private String table_catalog;   // Название базы данных, содержащей таблицу (всегда текущая база данных)
    private String table_schema;   // Название схемы, содержащей таблицу
    private String table_name;   // Название таблицы
    private String table_type;   // Тип таблицы
    private String self_referencing_column_name;   // Применение к функции, недоступной в PostgreSQL
    private String reference_generation;   // Применение к функции, недоступной в PostgreSQL
    private String user_defined_type_catalog;   // Название базы данных, в которой содержится тип (всегда текущая база данных)
    private String user_defined_type_schema;   // Название схемы, в которой содержится тип
    private String user_defined_type_name;   // Название базового типа данных
    private String is_insertable_into;   // Допуск к вставке данных в эту таблицу
    private String is_typed;   // Показатель принадлежности к типизированной таблице
    private String commit_action;   // Ещё не реализованная функция

    /**
     * Создание классической сущности таблицы.
     * @author Namespace Stedd
     * @param table используемая таблица
     */
    public ClassicEntity(String table)  {
        this.table = table;
        this.selectionRule = field -> {
            field.setAccessible(true);
            return field.getAnnotation(PrimaryKey.class) != null;
        };
        this.splitFields = ExoField.Split.create(this.getClass().getDeclaredFields(), this.selectionRule);
    }

    /**
     * Создание классической сущности таблицы из данных, полученных в результате классического SELECT-SQL-запроса.
     * @author Namespace Stedd
     * @param row строка SELECT-SQL-запроса
     * @param entityClass класс сущности
     * @return заполненная данными классическая сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public static <T extends ClassicEntity> T getFromDatabaseRow(Map<String, Object> row, Class<T> entityClass) {
        StringBuilder jsonObject = new StringBuilder("{");
        // Цикл по объектам
        for (String field : row.keySet()) {
            Object value = row.get(field);
            if (value != null) {
                String jsonValue = value instanceof Number || value instanceof Boolean ?
                        value.toString() :
                        '\'' + value.toString() + '\'';
                jsonObject.append('"').append(field).append('"')
                        .append(':').append(jsonValue).append(',');
            }
        }
        // TODO: Возможность указывать свои Adapters
        return databaseJson.fromJson(jsonObject.replace(jsonObject.length() - 1, jsonObject.length(), "}").toString(), entityClass);
    }

    /**
     * Получение классической сущности таблицы из данных, полученных в результате классического SELECT-SQL-запроса.
     * @author Namespace Stedd
     * @param data данные SELECT-SQL-запроса
     * @param entityClass класс сущности
     * @return заполненная данными классическая сущность таблицы
     * @param <T> универсальный параметр типа
     */
    public static <T extends ClassicEntity> T[] getFromDatabaseRows(List<Map<String, Object>> data, Class<T> entityClass) {
        // Создание массива объектов
        // noinspection unchecked
        T[] entities = (T[]) Array.newInstance(entityClass, data.size());
        // Цикл по строкам
        for (int i = 0; i < entities.length; i++) {
            entities[i] = getFromDatabaseRow(data.get(i), entityClass);
            // TODO: Цикл по полям сущности
            // TODO: Use New Method in NDC
        }
        // Возврат заполненной сущности
        return entities;
    }

    /**
     * Получение классического SQL-запроса по получению данных.
     * @author Namespace Stedd
     * @return строка классического SELECT-SQL-запроса
     */
    public static String getClassicSelectQuery() {
        return "SELECT * FROM " + new ClassicEntity("information_schema.tables").table + ';';
    }

    /**
     * Получение классического SQL-запроса по получению данных.
     * @author Namespace Stedd
     * @param table название таблицы
     * @return строка классического SELECT-SQL-запроса
     */
    public static String getClassicSelectQuery(String table) {
        return "SELECT * FROM " + table + ';';
    }

    /**
     * Получение классического SQL-запроса по получению данных.
     * @author Namespace Stedd
     * @param entity классическая сущность таблицы
     * @return строка классического SELECT-SQL-запроса
     */
    public static String getClassicSelectQuery(ClassicEntity entity) {
        return "SELECT * FROM " + entity.table + ';';
    }

    /**
     * Получение классического SQL-запроса по добавлению данных.
     * @author Namespace Stedd
     * @return строка классического INSERT-SQL-запроса
     */
    public String getClassicInsertQuery() {
        return RoadRunner.runWithException(() -> {
            // Определение вспомогательных переменных
            String delimiter = ",";
            int delimiterLength = delimiter.length();
            // Создание формировщиков полей и их значений для формирования запроса
            StringBuilder fields = new StringBuilder();
            StringBuilder values = new StringBuilder();
            // Получение полей класса
            Field[] classFields = this.getClass().getDeclaredFields();
            // Проход по полям класса
            for (Field field : classFields) {
                // Установка доступности текущего поля
                field.setAccessible(true);
                // Получение значения текущего поля
                Object value = field.get(this);
                // Сохранение названия и значения поля
                fields.append(field.getName()).append(delimiter);
                values.append(value != null ? "'" + value + "'" : null).append(delimiter);
            }
            // Возвращение результата запроса с удалением лишних разделителей
            return "INSERT INTO " + this.table +
                    " (" + ExoString.deleteLastChars(fields.toString(), delimiterLength) +
                    ") VALUES (" + ExoString.deleteLastChars(values.toString(), delimiterLength) + ");";
        }, " ;");
    }

    /**
     * Получение классического SQL-запроса по добавлению данных с возможностью обновления в исключительных случаях.
     * @author Namespace Stedd
     * @return строка классического INSERT-ON-CONFLICT-UPDATE-SQL-запроса
     */
    public String getClassicInsertOrUpdateQuery() {
        return RoadRunner.runWithException(() -> {
            // TODO: в зависимости от СУБД
            // Возврат INSERT-ON-CONFLICT-UPDATE-SQL-запроса на основе INSERT-SQL-запроса
            return this.getClassicInsertQuery().split(";")[0] +
                    " ON CONFLICT (" + ExoCollection.toArrayString(this.splitFields.getSelectedFields(), ",") +
                    ") DO UPDATE " + UpdateKeyPair.getSetCondition(this, this.splitFields.getFreeFields()) + ';';
        }, ";");
    }

    /**
     * Получение классического SQL-запроса по обновлению данных.
     * @author Namespace Stedd
     * @return строка классического UPDATE-SQL-запроса
     */
    public String getClassicUpdateQuery() {
        return RoadRunner.runWithException(() -> {
            // Получение разделённых полей
            String filterPairs = FilterKeyPair.getWhereCondition(this, this.splitFields.getSelectedFields()),
                    updatePairs = UpdateKeyPair.getSetCondition(this, this.splitFields.getFreeFields());
            return "UPDATE " + this.table + updatePairs + filterPairs + ";";
        }, ";");
    }

    /**
     * Получение классического SQL-запроса по удалению данных.
     * @author Namespace Stedd
     * @return строка классического DELETE-SQL-запроса
     */
    public String getClassicDeleteQuery() {
        // Получение разделённых полей
        String filter = FilterKeyPair.getWhereCondition(this, this.splitFields.getSelectedFields());
        return ExoString.notNullStatus(filter) ? "DELETE FROM " + this.table + filter + ';' : "";
    }

    /**
     * Преобразование сущности в строку.
     * @author Namespace Stedd
     * @return строчная сущность
     */
    @Override
    public String toString() {
        return this.toJsonString();
    }

}
