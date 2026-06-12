package namespace.stedd.database.logic;

import namespace.stedd.data.Converter;
import namespace.stedd.data.type.number.Range;
import namespace.stedd.database.field.Column;

import java.util.ArrayList;
import java.util.List;

/**
 * Перечисление возможных вариантов фильтрации выборки данных.
 * @author Namespace Stedd
 */
public enum Where {
    /*
    Основные операторы сравнения в SQL:
    «=» — равно;
    «>» — больше;
    «<» — меньше;
    «>=» — больше или равно;
    «<=» — меньше или равно;
    «<>» — не равно;

    Другие операторы
    В SQL есть еще несколько полезных операторов, позволяющих задавать условия:
    BETWEEN — проверка на вхождение в диапазон значений;
    IN — проверка совпадения хотя бы с одним значением;
    LIKE — проверка совпадений по шаблону;
    IS NULL — возвращает true, если значение равно null.
     */

    EQUALS("="),
    GREATER_THAN(">"),
    LESS_THAN("<"),
    GREATER_THAN_OR_EQUALS(">="),
    LESS_THAN_OR_EQUALS("<="),
    NOT_EQUALS("<>"),

    BETWEEN("BETWEEN"),
    IN("IN"),
    LIKE("LIKE"),
    IS_NULL("IS NULL"),
    ;

    private final String operator;   // Оператор условия выборки

    /**
     * Создание возможного варианта фильтрации.
     * @author Namespace Stedd
     * @param operator оператор условия выборки
     */
    Where(String operator) {
        this.operator = operator;
    }

    /**
     * Получение оператора условия выборки.
     * @author Namespace Stedd
     * @return оператор условия выборки
     */
    public String getOperator() {
        return this.operator;
    }

    /**
     * Создание нового Конструктора фильтрации.
     * @author Namespace Stedd
     * @return новый Конструктор фильтрации
     */
    public static Builder.New newBuilder() {
        return new Builder.New();
    }

    /**
     * Конструктор фильтрации.
     * @author Namespace Stedd
     */
    public static class Builder {

        /**
         * Условия фильтрации.
         */
        private StringBuilder conditions;

        /**
         * Создание Конструктора фильтрации с классической фильтрацией.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         */
        public Builder(String column, Where condition, Object value) {
            this.conditions = new StringBuilder("WHERE ")
                    .append(this.conditional(column, condition, value));
        }

        /**
         * Создание Конструктора фильтрации с возможным диапазоном.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         */
        public Builder(String column, Range range) {
            this.conditions = new StringBuilder("WHERE ")
                    .append(this.conditionalBetween(column, range));
        }

        /**
         * Создание Конструктора фильтрации с возможным диапазоном.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         */
        public Builder(String column, Object min, Object max) {
            this.conditions = new StringBuilder("WHERE ")
                    .append(this.conditionalBetween(column, min, max));
        }

        /**
         * Создание Конструктора фильтрации с указанием содержания значения в списке указанных.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         */
        public Builder(String column, Object... values) {
            this.conditions = new StringBuilder("WHERE ")
                    .append(this.conditionalIn(column, values));
        }

        /**
         * Конструирование нового условия.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return новое условие
         */
        private String conditional(String column, Where condition, Object value) {
            return switch (condition) {
                case EQUALS, GREATER_THAN, LESS_THAN, GREATER_THAN_OR_EQUALS, LESS_THAN_OR_EQUALS, NOT_EQUALS, LIKE, IS_NULL
                        -> column + ' ' + condition.operator + ' ' + Column.valueCorrection(value);
                case BETWEEN -> this.conditionalBetween(column, value, null);
                case IN -> this.conditionalIn(column, value);
            };
        }

        /**
         * Конструирование нового условия нахождения числа между двумя указанными.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         * @return новое условие
         */
        private String conditionalBetween(String column, Range range) {
            return this.conditionalBetween(column, range.getMin(), range.getMax());
        }

        /**
         * Конструирование нового условия нахождения числа между двумя указанными.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return новое условие
         */
        private String conditionalBetween(String column, Object min, Object max) {
            if (min == null && max == null) {
                return "";
            }
            else if (min == null) {
                return conditional(column, LESS_THAN_OR_EQUALS, Column.valueCorrection(max));
            }
            else if (max == null) {
                return conditional(column, GREATER_THAN_OR_EQUALS, Column.valueCorrection(min));
            }
            else {
                return column + " BETWEEN " + Column.valueCorrection(min) + " AND " + Column.valueCorrection(max);
            }
        }

        /**
         * Конструирование нового условия нахождения значения среди указанных.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         * @return новое условие
         */
        private String conditionalIn(String column, Object... values) {
            List<String> correctValues = new ArrayList<>();
            for (Object value : values) {
                correctValues.add(Column.valueCorrection(value));
            }
            return !correctValues.isEmpty() ?
                    column + " IN (" + Converter.toListString(correctValues, ", ") + ")" :
                    "";
        }

        /**
         * Открытие скобки для записи условия.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации с открытой скобкой
         */
        public OpenedBracket openBracketWith(LogicOperator logicOperator, String column, Where condition, Object value) {
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" (")
                    .append(this.conditional(column, condition, value));
            return new OpenedBracket(this);
        }

        /**
         * Открытие скобки для записи условия.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         * @return Конструктор фильтрации с открытой скобкой
         */
        public OpenedBracket openBracketWith(LogicOperator logicOperator, String column, Range range) {
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" (")
                    .append(this.conditionalBetween(column, range));
            return new OpenedBracket(this);
        }

        /**
         * Открытие скобки для записи условия.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации с открытой скобкой
         */
        public OpenedBracket openBracketWith(LogicOperator logicOperator, String column, Object min, Object max) {
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" (")
                    .append(this.conditionalBetween(column, min, max));
            return new OpenedBracket(this);
        }

        /**
         * Открытие скобки для записи условия.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         * @return Конструктор фильтрации с открытой скобкой
         */
        public OpenedBracket openBracketWith(LogicOperator logicOperator, String column, Object... values) {
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" (")
                    .append(this.conditionalIn(column, values));
            return new OpenedBracket(this);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder not(String column, Where condition, Object value) {
            return this.where(LogicOperator.NOT, column, condition, value);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column столбец
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder not(Column column, Where condition, Object value) {
            return this.not(column.getName(), condition, value);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder or(String column, Where condition, Object value) {
            return this.where(LogicOperator.OR, column, condition, value);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder or(Column column, Where condition, Object value) {
            return this.or(column.getName(), condition, value);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder and(String column, Where condition, Object value) {
            return this.where(LogicOperator.AND, column, condition, value);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder and(Column column, Where condition, Object value) {
            return this.and(column.getName(), condition, value);
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column название столбца
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, String column, Where condition, Object value) {
            column = Column.correction(column);
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" ")
                    .append(this.conditional(column, condition, value));
            return this;
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column столбец
         * @param condition условие
         * @param value значение
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, Column column, Where condition, Object value) {
            return this.where(logicOperator, column.getName(), condition, value);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder not(String column, Range range) {
            return this.where(LogicOperator.NOT, column, range);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column столбец
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder not(Column column, Range range) {
            return this.not(column.getName(), range);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder or(String column, Range range) {
            return this.where(LogicOperator.OR, column, range);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder or(Column column, Range range) {
            return this.or(column.getName(), range);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder and(String column, Range range) {
            return this.where(LogicOperator.AND, column, range);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder and(Column column, Range range) {
            return this.and(column.getName(), range);
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column название столбца
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, String column, Range range) {
            column = Column.correction(column);
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" ")
                    .append(this.conditionalBetween(column, range));
            return this;
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column столбец
         * @param range диапазон значений
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, Column column, Range range) {
            return this.where(logicOperator, column.getName(), range);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder not(String column, Object min, Object max) {
            return this.where(LogicOperator.NOT, column, min, max);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column столбец
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder not(Column column, Object min, Object max) {
            return this.not(column.getName(), min, max);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder or(String column, Object min, Object max) {
            return this.where(LogicOperator.OR, column, min, max);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder or(Column column, Object min, Object max) {
            return this.or(column.getName(), min, max);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder and(String column, Object min, Object max) {
            return this.where(LogicOperator.AND, column, min, max);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder and(Column column, Object min, Object max) {
            return this.and(column.getName(), min, max);
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column название столбца
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, String column, Object min, Object max) {
            column = Column.correction(column);
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" ")
                    .append(this.conditionalBetween(column, min, max));
            return this;
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column столбец
         * @param min минимальное значение
         * @param max максимальное значение
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, Column column, Object min, Object max) {
            return this.where(logicOperator, column.getName(), min, max);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder not(String column, Object... values) {
            return this.where(LogicOperator.NOT, column, values);
        }

        /**
         * Добавление условия отрицания.
         * @author Namespace Stedd
         * @param column столбец
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder not(Column column, Object... values) {
            return this.not(column.getName(), values);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder or(String column, Object... values) {
            return this.where(LogicOperator.OR, column, values);
        }

        /**
         * Добавление условия дизъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder or(Column column, Object... values) {
            return this.or(column.getName(), values);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column название столбца
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder and(String column, Object... values) {
            return this.where(LogicOperator.AND, column, values);
        }

        /**
         * Добавление условия конъюнкции.
         * @author Namespace Stedd
         * @param column столбец
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder and(Column column, Object... values) {
            return this.and(column.getName(), values);
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column название столбца
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, String column, Object... values) {
            column = Column.correction(column);
            this.conditions.append(" ")
                    .append(logicOperator.name())
                    .append(" ")
                    .append(this.conditionalIn(column, values));
            return this;
        }

        /**
         * Добавление условия.
         * @author Namespace Stedd
         * @param logicOperator логический оператор
         * @param column столбец
         * @param values возможные значения
         * @return Конструктор фильтрации
         */
        public Builder where(LogicOperator logicOperator, Column column, Object... values) {
            return this.where(logicOperator, column.getName(), values);
        }

        /**
         * Конструирование порядка сортировки.
         * @author Namespace Stedd
         * @return порядок сортировки
         */
        public String build() {
            return conditions.toString();
        }

        /**
         * Получение нового Конструктора фильтрации
         * для избежания диссонанса выбора между
         * неправильно используемыми функциями,
         * или логичности происходящего,
         * или отклонения от завещаний предков с конструктором без параметров.
         * @author Namespace Stedd
         */
        public static class New {

            /**
             * Создание классического первого условия выборки.
             * @author Namespace Stedd
             * @param column название столбца
             * @param condition условие
             * @param value значение
             * @return Конструктор фильтрации
             */
            public Builder conditionalInit(String column, Where condition, Object value) {
                return new Builder(column, condition, value);
            }

            /**
             * Создание первого условия выборки с возможным диапазоном.
             * @author Namespace Stedd
             * @param column название столбца
             * @param range диапазон значений
             * @return Конструктор фильтрации
             */
            public Builder conditionalInit(String column, Range range) {
                return new Builder(column, range);
            }

            /**
             * Создание первого условия выборки с возможным диапазоном.
             * @author Namespace Stedd
             * @param column название столбца
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор фильтрации
             */
            public Builder conditionalInit(String column, Object min, Object max) {
                return new Builder(column, min, max);
            }

            /**
             * Создание первого условия выборки с указанием содержания значения в списке указанных.
             * @author Namespace Stedd
             * @param column название столбца
             * @param values возможные значения
             * @return Конструктор фильтрации
             */
            public Builder conditionalInit(String column, Object... values) {
                return new Builder(column, values);
            }

        }

        /**
         * Конструктор с открытой скобкой.
         * @author Namespace Stedd
         */
        public static class OpenedBracket {

            /**
             * Конструктор фильтрации.
             */
            private final Builder whereBuilder;

            /**
             * Открытие скобки в Конструкторе фильтрации.
             * @author Namespace Stedd
             * @param whereBuilder Конструктор фильтрации
             */
            public OpenedBracket(Builder whereBuilder) {
                this.whereBuilder = whereBuilder;
            }

            /**
             * Закрытие скобки для записи условия.
             * @author Namespace Stedd
             * @return Конструктор фильтрации
             */
            public Builder closeBracket() {
                this.whereBuilder.conditions.append(")");
                return this.whereBuilder;
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column название столбца
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(String column, Where condition, Object value) {
                return this.where(LogicOperator.NOT, column, condition, value);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column столбец
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(Column column, Where condition, Object value) {
                return this.not(column.getName(), condition, value);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(String column, Where condition, Object value) {
                return this.where(LogicOperator.OR, column, condition, value);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(Column column, Where condition, Object value) {
                return this.or(column.getName(), condition, value);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(String column, Where condition, Object value) {
                return this.where(LogicOperator.AND, column, condition, value);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(Column column, Where condition, Object value) {
                return this.and(column.getName(), condition, value);
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column название столбца
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, String column, Where condition, Object value) {
                this.whereBuilder.where(logicOperator, column, condition, value);
                return this;
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column столбец
             * @param condition условие
             * @param value значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, Column column, Where condition, Object value) {
                return this.where(logicOperator, column.getName(), condition, value);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column название столбца
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(String column, Range range) {
                return this.where(LogicOperator.NOT, column, range);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column столбец
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(Column column, Range range) {
                return this.not(column.getName(), range);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(String column, Range range) {
                return this.where(LogicOperator.OR, column, range);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(Column column, Range range) {
                return this.or(column.getName(), range);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(String column, Range range) {
                return this.where(LogicOperator.AND, column, range);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(Column column, Range range) {
                return this.and(column.getName(), range);
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column название столбца
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, String column, Range range) {
                this.whereBuilder.where(logicOperator, column, range);
                return this;
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column столбец
             * @param range диапазон значений
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, Column column, Range range) {
                return this.where(logicOperator, column.getName(), range);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column название столбца
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(String column, Object min, Object max) {
                return this.where(LogicOperator.NOT, column, min, max);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column столбец
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(Column column, Object min, Object max) {
                return this.not(column.getName(), min, max);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(String column, Object min, Object max) {
                return this.where(LogicOperator.OR, column, min, max);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(Column column, Object min, Object max) {
                return this.or(column.getName(), min, max);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(String column, Object min, Object max) {
                return this.where(LogicOperator.AND, column, min, max);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(Column column, Object min, Object max) {
                return this.and(column.getName(), min, max);
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column название столбца
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, String column, Object min, Object max) {
                this.whereBuilder.where(logicOperator, column, min, max);
                return this;
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column столбец
             * @param min минимальное значение
             * @param max максимальное значение
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, Column column, Object min, Object max) {
                return this.where(logicOperator, column.getName(), min, max);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column название столбца
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(String column, Object... values) {
                return this.where(LogicOperator.NOT, column, values);
            }

            /**
             * Добавление условия отрицания.
             * @author Namespace Stedd
             * @param column столбец
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket not(Column column, Object... values) {
                return this.not(column.getName(), values);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(String column, Object... values) {
                return this.where(LogicOperator.OR, column, values);
            }

            /**
             * Добавление условия дизъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket or(Column column, Object... values) {
                return this.or(column.getName(), values);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column название столбца
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(String column, Object... values) {
                return this.where(LogicOperator.AND, column, values);
            }

            /**
             * Добавление условия конъюнкции.
             * @author Namespace Stedd
             * @param column столбец
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket and(Column column, Object... values) {
                return this.and(column.getName(), values);
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column название столбца
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, String column, Object... values) {
                this.whereBuilder.where(logicOperator, column, values);
                return this;
            }

            /**
             * Добавление условия.
             * @author Namespace Stedd
             * @param logicOperator логический оператор
             * @param column столбец
             * @param values возможные значения
             * @return Конструктор с открытой скобкой
             */
            public OpenedBracket where(LogicOperator logicOperator, Column column, Object... values) {
                return this.where(logicOperator, column.getName(), values);
            }

        }

    }

}
