package namespace.stedd.database.data;

import namespace.stedd.database.crud.component.Order;

import java.util.ArrayList;

/**
 * Структура поля таблицы.
 * @author Namespace Stedd
 */
public class Field {
    private String name;   /// Название поля таблицы
    private String value;   /// Значение, записанное в это поле

    /**
     * Создание поля таблицы.
     * @author Namespace Stedd
     * @param name название поля таблицы
     * @param value значение записанное в это поле
     */
    public Field(String name, String value) {
        this.name = name;
        this.value = value;
    }

    /**
     * Получение названия поля.
     * @author Namespace Stedd
     * @return название поля таблицы
     */
    public String name() {
        return this.name;
    }

    /**
     * Получение записанного значения поля.
     * @author Namespace Stedd
     * @return значение, записанное в поле таблицы
     */
    public String value() {
        return this.value;
    }

    /**
     * Получение строчного представления объекта Поле таблицы.
     * @author Namespace Stedd
     * @return стрчоное представление Поля таблицы
     */
    @Override
    public String toString() {
        value = value != null && !value.isEmpty() && !value.toLowerCase().equals("null") ?
                value.contains("%") ?
                        " LIKE '" + value + "'" :
                        " = '" + value + "'" :
                " IS NULL";
        return name + value;
    }

    /**
     * Определение узкоспециализированного Поля таблицы.
     * <br>
     * Данное Поле определяет сортировку данных.
     * <br>
     * У каждого Поля:
     * <ol>
     *     <li> Поле таблицы "name" </li>
     *     <li> Порядок сортировки "value" </li>
     *     <ul>
     *         <li> Само записанное значение должно быть в виде "String.parse(Boolean)" </li>
     *         <li> Обратный порядок указывается значением "False" </li>
     *         <li> Прямой порядок указывается значением "True" </li>
     *         <li> При отсутствии сортировки Поле (или вся переменная Поля) указывается "Null" </li>
     *     </ul>
     * </ol>
     * @author Namespace Stedd
     * @param additions список, в который нужно записать порядок сортировки при его наличии
     * @return список с определённым порядком сортировки данных
     */
    public ArrayList<String> detectOrder(ArrayList<String> additions) {
        if (this.isValid() && value != null) {
            boolean sorting = Boolean.parseBoolean(value);
            additions.add(" ORDER BY " + name + " " +  (sorting ? Order.ASC : Order.DESC));
        }
        return additions;
    }

    /**
     * Определить действительность Поля таблицы с точки зрения ограничений.
     * @author Namespace Stedd
     * @return действительность Поля таблицы
     */
    public boolean isValid() {
        return this.name != null && !this.name.isEmpty();
    }

    /**
     * Определение действительности Полей таблицы.
     * @author Namespace Stedd
     * @param list полный список Полей таблицы
     * @return список только действительных полей таблицы
     */
    public static ArrayList<Field> detectValid(ArrayList<Field> list) {
        if (list != null) list.removeIf(field -> !field.isValid());
        else list = new ArrayList<>();
        return list;
    }

    /**
     * Определение записываемых Полей и их значений.
     * @author Namespace Stedd
     * @param fields перечисление записываемых Полей и их значений
     * @return записываемые Поля
     */
    public static Field insertEnum(ArrayList<Field> fields) {
        StringBuilder names = new StringBuilder(), values = new StringBuilder();
        for (Field field : fields) {
            if (field.isValid()) {
                names.append(field.name).append(", ");
                values.append('\'').append(field.value).append("\',");
            }
        }
        names.insert(0, " (");
        names.replace(names.length() - 1, names.length(), ") ");
        values.insert(0, " (");
        values.replace(values.length() - 1, values.length(), ") ");
        return new Field(names.toString(), values.toString());
    }

    /**
     * Определение перезаписываемых Полей и их значений.
     * @author Namespace Stedd
     * @param fields перечисление перезаписываемых Полей и их значений
     * @param keys перечисление ключей обновления таблицы
     * @param crosshairParameter ключ связывания ключей обновления
     * @return перезаписываемые Поля
     */
    public static Field updateEnum(ArrayList<Field> fields, ArrayList<Field> keys, String crosshairParameter) {
        return new Field(
                " WHERE " + toFieldEquation(keys, crosshairParameter),
                toFieldEquation(fields, ",")
        );
    }

    /**
     * Преобразование поля в строку равенства обновления.
     * @author NamespaceStedd
     * @param fields преобразуемые поля
     * @param typedDelimiter типизированный разделитель
     * @return строка равенства
     */
    private static String toFieldEquation(ArrayList<Field> fields, String typedDelimiter) {
        StringBuilder equation = new StringBuilder();
        for (Field field : fields)
            if (field.isValid())
                equation.append(field).append(typedDelimiter);
                // equation.append(field.name).append('=').append('\'').append(field.value).append("\',");
        if (equation.length() < typedDelimiter.length()) {
            return "";
        }
        return equation.delete(equation.length() - typedDelimiter.length(), equation.length()).toString();
    }
}
