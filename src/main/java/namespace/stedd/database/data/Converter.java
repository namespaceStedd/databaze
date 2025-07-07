package namespace.stedd.database.data;

import java.lang.reflect.Array;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Преобразование данных.
 * @author Namespace Stedd
 */
public class Converter {

    /**
     * Преобразование списка объектов в строку с указанным разделителем.
     * @author Namespace Stedd
     * @param stringable преобразуемый список
     * @param delimiter разделитель для списка данных
     * @param ifNull значение строки при пустом списке
     * @return перечисление объектов в строчном виде
     * @param <T> неопределённый тип данных (списка)
     */
    public static <T> String toString(ArrayList<T> stringable, String delimiter, String ifNull) {
        if (stringable != null && !stringable.isEmpty()) {
            StringBuilder enumeration = new StringBuilder();
            for (T t : stringable)
                if (t != null)
                    enumeration.append(t).append(delimiter);
            if (!enumeration.isEmpty())
                enumeration.delete(enumeration.length() - delimiter.length(), enumeration.length()).toString();
            return enumeration.toString();
        }
        return ifNull;
    }

    /**
     * Преобразование списка объектов в их массив.
     * @author Namespace Stedd
     * @param list преобразуемый список объектов
     * @param t класс списка
     * @return массив объектов
     * @param <T> класс выходного объекта
     */
    public static <T> T[] toArray(ArrayList<T> list, Class<T> t) {
        // noinspection unchecked
        T[] array = (T[]) Array.newInstance(t, list.size());
        for (int i = 0; i < array.length; i++) array[i] = list.get(i);
        return array;
    }

    /**
     * Преобразование массива объектов в их список.
     * @author Namespace Stedd
     * @param array преобразуемый массив объектов
     * @param t класс массива
     * @return список объектов
     * @param <T> класс выходного объекта
     */
    public static <T> ArrayList<T> toList(T[] array, Class<T> t) {
        ArrayList<T> list = new ArrayList<>();
        for (T element : array)
            if (element != null)
                list.add(element);
        return list;
    }

    /**
     * Преобразование полученного ответа на запрос в список строк.
     * @author Namespace Stedd
     * @param queryResult результат выполнения запроса
     * @return список строк таблицы
     * @throws SQLException SQL-исключение
     */
    public static ArrayList<HashMap<String, Object>> toRows(ResultSet queryResult) throws SQLException {
        ArrayList<HashMap<String, Object>> rows = new ArrayList<>();
        ResultSetMetaData metaData = queryResult.getMetaData();
        while (queryResult.next()) {
            HashMap<String, Object> row = new HashMap<>();
            for (int i = 1; i <= metaData.getColumnCount(); i++)
                row.put(metaData.getColumnName(i), queryResult.getObject(i));
            rows.add(row);
        }
        return rows;
    }

}
