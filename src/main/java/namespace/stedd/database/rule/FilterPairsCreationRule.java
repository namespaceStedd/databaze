package namespace.stedd.database.rule;

import namespace.stedd.data.reflection.AnnotationSplitter;
import namespace.stedd.data.type.KeyPair;
import namespace.stedd.database.ClassicEntity;

import java.lang.reflect.Field;

/**
 * Правило преобразования поля в строку фильтрующей пары "ключ-значение".
 * @author Namespace Stedd
 */
@Deprecated(since = "2.1", forRemoval = true)
public class FilterPairsCreationRule implements AnnotationSplitter.FieldRule {

    private final ClassicEntity entity;   // Классическая сущность таблицы

    /**
     * Создание правила преобразования поля в строку фильтрующей пары "ключ-значение".
     * @author Namespace Stedd
     * @param entity классическая сущность таблицы
     */
    public FilterPairsCreationRule(ClassicEntity entity) {
        this.entity = entity;
    }

    /**
     * Создание правила преобразования поля в строку фильтрующей пары "ключ-значение".
     * @author Namespace Stedd
     * @param entity классическая сущность таблицы
     * @return правило преобразования поля в строку фильтрующей пары "ключ-значение"
     */
    public static FilterPairsCreationRule create(ClassicEntity entity) {
        return new FilterPairsCreationRule(entity);
    }

    /**
     * Преобразование поля в строку фильтрующей пары "ключ-значение".
     * @author Namespace Stedd
     * @param field поле класса
     * @return пара "ключ-значение"
     */
    @Override
    public String toString(Field field) {
        try {
            return this.getFilterPair(field);
        }
        catch (IllegalAccessException ignored) {
            return "";
        }
    }

    /**
     * Получение пары ключ-значения запроса по фильтрации данных.
     * @author Namespace Stedd
     * @param field поле с записанными данными
     * @return пара ключ-значения
     * @throws IllegalAccessException исключение недоступности поля
     */
    private String getFilterPair(Field field) throws IllegalAccessException {
        field.setAccessible(true);
        String name = field.getName();
        Object value = field.get(this.entity);
        return getFilterPair(name, value);
    }

    /**
     * Получение пары ключ-значения запроса по фильтрации данных.
     * @author Namespace Stedd
     * @param column название столбца
     * @param value значение столбца
     * @return пара ключ-значения
     */
    public static String getFilterPair(String column, Object value) {
        return column + (value != null ? " = '" + value + "'" : " IS null");
    }

    /**
     * Получение пары ключ-значения запроса по фильтрации данных.
     * @author Namespace Stedd
     * @param keyPair пара ключ-значение
     * @return пара ключ-значения
     */
    public static String getFilterPair(KeyPair keyPair) {
        return getFilterPair(keyPair.getKey(), keyPair.getValue());
    }

}
