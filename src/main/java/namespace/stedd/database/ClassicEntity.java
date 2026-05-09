package namespace.stedd.database;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import namespace.stedd.data.Converter;
import namespace.stedd.data.reflection.AnnotationSplitter;
import namespace.stedd.data.type.ExObject;
import namespace.stedd.data.type.ExoString;
import namespace.stedd.database.adapter.TimeStampAdapter;
import namespace.stedd.database.field.constraints.PrimaryKey;
import namespace.stedd.database.rule.FilterPairsCreationRule;
import namespace.stedd.database.rule.UpdatePairsCreationRule;
import namespace.stedd.runnable.RoadRunner;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Классическая сущность таблицы.
 * TODO: Подумать над тем, чтобы создавать статические ЭКЗЕМПЛЯРЫ CreationRule, а не динамические...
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

    protected transient String table;   // Используемая таблица
    protected final transient FilterPairsCreationRule filterPairsCreationRule;   // Правило преобразования поля в строку фильтрующей пары "ключ-значение"
    protected final transient UpdatePairsCreationRule updatePairsCreationRule;   // Правило преобразования поля в строку обновляющей пары "ключ-значение"

    /**
     * Создание классической сущности таблицы.
     * @author Namespace Stedd
     * @param table используемая таблица
     */
    public ClassicEntity(String table)  {
        this.table = table;
        this.filterPairsCreationRule = FilterPairsCreationRule.create(this);
        this.updatePairsCreationRule = UpdatePairsCreationRule.create(this);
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
            // Получение разделённых полей
            AnnotationSplitter.Fields splittedFields = AnnotationSplitter.split(this, PrimaryKey.class);
            String filterFields = splittedFields.getAnnotatedFields(",");
            // TODO: в зависимости от СУБД
            // Возврат INSERT-ON-CONFLICT-UPDATE-SQL-запроса на основе INSERT-SQL-запроса
            return this.getClassicInsertQuery().split(";")[0] +
                    " ON CONFLICT (" + filterFields +
                    ") DO UPDATE SET " + splittedFields.getFields(false, ",", this.updatePairsCreationRule) + ';';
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
            AnnotationSplitter.Fields splittedFields = AnnotationSplitter.split(this, PrimaryKey.class);
            String filterPairs = splittedFields.getFields(true, " AND ", this.filterPairsCreationRule),
                    updatePairs = splittedFields.getFields(false, ",", this.updatePairsCreationRule);
            return "UPDATE " + this.table + " SET " + updatePairs + " WHERE " + filterPairs + ";";
        }, ";");
    }

    /**
     * Получение классического SQL-запроса по удалению данных.
     * @author Namespace Stedd
     * @return строка классического DELETE-SQL-запроса
     */
    public String getClassicDeleteQuery() {
        // Получение разделённых полей
        AnnotationSplitter.Fields splittedFields = AnnotationSplitter.split(this, PrimaryKey.class);
        return "DELETE FROM " + this.table + " WHERE " + splittedFields.getFields(true, " AND ", this.filterPairsCreationRule) + ';';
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
