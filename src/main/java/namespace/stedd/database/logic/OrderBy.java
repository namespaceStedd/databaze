package namespace.stedd.database.logic;

import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.database.field.Column;

import java.util.ArrayList;
import java.util.List;

/**
 * Перечисление возможных порядков сортировок.
 * @author Namespace Stedd
 */
public enum OrderBy {

    NONE,   // Без сортировок
    ASC,   // Сортировка по возрастанию
    DESC,   // Сортировка по убыванию
    ;

    /**
     * Получение сортировки с названием столбца.
     * @author Namespace Stedd
     * @param column название столбца
     * @return запись сортировки
     */
    public String withColumn(String column) {
        return this.withColumn(column, false);
    }

    /**
     * Получение сортировки с названием столбца.
     * @author Namespace Stedd
     * @param column столбец таблицы
     * @return запись сортировки
     */
    public String withColumn(Column column) {
        return this.withColumn(column.getName(), false);
    }

    /**
     * Получение сортировки с названием столбца.
     * @author Namespace Stedd
     * @param column название столбца
     * @param prefixNeed необходимость в ORDER BY префиксе
     * @return запись сортировки
     */
    public String withColumn(String column, boolean prefixNeed) {
        if (column == null) {
            return "";
        }
        // column = column.split(" ")[0];
        column = Column.correction(column);
        if (column.isEmpty() || this.equals(NONE)) {
            return "";
        }
        return (prefixNeed ? "ORDER BY " : "") + column + ' ' + this.name();
    }

    /**
     * Получение сортировки с названием столбца.
     * @author Namespace Stedd
     * @param column столбец таблицы
     * @param prefixNeed необходимость в ORDER BY префиксе
     * @return запись сортировки
     */
    public String withColumn(Column column, boolean prefixNeed) {
        return this.withColumn(column.getName(), prefixNeed);
    }

    /**
     * Создание Конструктора перечислений сортировок.
     * @author Namespace Stedd
     * @return Конструктор перечислений сортировок
     */
    public static Builder newBuilder() {
        return new Builder();
    }

    /**
     * Конструктор перечислений сортировок.
     * @author Namespace Stedd
     */
    public static class Builder {

        /**
         * Постфикс запроса по сортировке.
         */
        private final List<String> sorting;

        /**
         * Создание Конструктора перечислений сортировок.
         * @author Namespace Stedd
         */
        public Builder() {
            // this.sorting = "ORDER BY";
            this.sorting = new ArrayList<>();
        }

        /**
         * Добавление сортировки.
         * @author Namespace Stedd
         * @param column сортируемый столбец
         * @param order порядок сортировки
         * @return Конструктор перечислений сортировок
         */
        public Builder orderBy(String column, OrderBy order) {
            String ordered = order.withColumn(column);
            if (!ordered.isEmpty()) {
                this.sorting.add(ordered);
            }
            return this;
        }

        /**
         * Добавление сортировки.
         * @author Namespace Stedd
         * @param column сортируемый столбец
         * @param order порядок сортировки
         * @return Конструктор перечислений сортировок
         */
        public Builder orderBy(Column column, OrderBy order) {
            return this.orderBy(column.getName(), order);
        }

        /**
         * Конструирование порядка сортировки.
         * @author Namespace Stedd
         * @return порядок сортировки
         */
        public String build() {
            // return this.sorting != null ? this.sorting : "";
            return !this.sorting.isEmpty() ?
                    "ORDER BY " + ExoCollection.toListString(this.sorting, ", ") :
                    "";
        }

    }

}
