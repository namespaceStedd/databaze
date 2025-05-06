package namespace.stedd.database.data;

import java.lang.reflect.Array;
import java.util.ArrayList;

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

}
