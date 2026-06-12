package namespace.stedd.database.field;

import namespace.stedd.data.type.ExoString;

/**
 * Столбец таблицы.
 * @author Namespace Stedd
 * @param name название столбца
 * TODO: Values
 */
public record Column(String name) {

    /**
     * Создание столбца таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     */
    public Column(String name) {
        this.name = correction(name);
    }

    /**
     * Получение названия столбца
     * @author Namespace Stedd
     * @return название столбца
     */
    public String getName() {
        return this.name;
    }

    /**
     * Проверка названия столбца на корректное название.
     * @author Namespace Stedd
     * @param name название столбца
     * @return статус корректности названия
     */
    public static boolean isValidName(String name) {
        for (char charee : name.toCharArray()) {
            if (!isValidNameChar(charee)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Проверка символа из названия столбца на корректность его использования.
     * @author Namespace Stedd
     * @param charee проверяемый символ
     * @return статус корректности использования символа
     */
    public static boolean isValidNameChar(char charee) {
        boolean isDigit = Character.isDigit(charee),
                isLetter = Character.isLetter(charee),
                isCorrectSymbol = charee == '$' || charee == '_';
        return isDigit || isLetter || isCorrectSymbol;
    }

    /**
     * Правка названия столбца при необходимости.
     * @author Namespace Stedd
     * @param name название столбца
     */
    public static String correction(String name) {
        return isBackquoteEnclosingNeed(name) ? "`" + name + "`" : name;
    }

    /**
     * Проверка необходимости заключения названия столбца в обратные кавычки.
     * @author Namespace Stedd
     * @param name название столбца
     * @return необходимость заключения в обратные кавычки
     */
    public static boolean isBackquoteEnclosingNeed(String name) {
        // Если строка пустая, оборачиваем в обратные кавычки
        if (!ExoString.notNullStatus(name)) {
            return true;
        }
        // Берём первый и последний символы
        char firstChar = name.charAt(0),
                lastChar = name.charAt(name.length() - 1);
        // Если первый символ – цифра или знак доллара, оборачиваем в обратные кавычки
        if (Character.isDigit(firstChar) || firstChar == '$') {
            return true;
        }
        // Если уже обёрнуто в обратные кавычки,
        // т.е. первый и последний символы в неодносимвольной строке –
        // обратные кавычки, то оборачивать повторно не нужно
        if (firstChar == '`' && lastChar == '`' && name.length() > 1) {
            return false;
        }
        // TODO: BlackList
        // Остальные проверки – на корректность всей строки
        return !isValidName(name);
    }

    /**
     * Корректирование значения для SQL-формата.
     * @author Namespace Stedd
     * // TODO: ClEnt
     * @param value корректируемое значение
     * @return корректное значение
     */
    public static String valueCorrection(Object value) {
        if (value == null) {
            return "NULL";
        }
        return value instanceof Number || value instanceof Boolean ?
                value.toString() :
                '\'' + value.toString() + '\'';
    }

    /**
     * Преобразование столбца в строку.
     * @author Namespace Stedd
     * @return строчное представление столбца
     */
    @Override
    public String toString() {
        return this.getName();
    }

}
