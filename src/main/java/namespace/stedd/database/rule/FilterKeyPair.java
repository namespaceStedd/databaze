package namespace.stedd.database.rule;

import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.data.type.ExoString;
import namespace.stedd.data.type.KeyPair;
import namespace.stedd.database.ClassicEntity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Пара ключ-значения для SQL-запросов по фильтрации данных.
 * @author Namespace Stedd
 */
public class FilterKeyPair extends KeyPair {

    /**
     * Создание фильтрующей пары ключ-значение.
     * @author Namespace Stedd
     * @param key ключ
     * @param value значение
     */
    public FilterKeyPair(String key, Object value) {
        super(key, value);
    }

    /**
     * Создание фильтрующей пары ключ-значение по полю и экземпляру класса, хранящему это значение.
     * @author Namespace Stedd
     * @param field поле класса
     * @param instance экземпляр класса
     */
    public FilterKeyPair(Field field, Object instance) {
        super(field, instance);
    }

    /**
     * Создание фильтрующей пары ключ-значение.
     * @author Namespace Stedd
     * @param key ключ
     * @param value значение
     * @return пара ключ-значение по фильтрации данных
     */
    public static FilterKeyPair create(String key, Object value) {
        return new FilterKeyPair(key, value);
    }

    /**
     * Создание фильтрующей пары ключ-значение по полю и экземпляру класса, хранящему это значение.
     * @author Namespace Stedd
     * @param field поле класса
     * @param instance экземпляр класса
     * @return пара ключ-значение по фильтрации данных
     */
    public static FilterKeyPair create(Field field, Object instance) {
        return new FilterKeyPair(field, instance);
    }

    /**
     * Получение условия фильтрации по переданным парам ключ-значение.
     * @author Namespace Stedd
     * @param filters перечисление условий фильтрации
     * @return готовый фильтр
     */
    public static String getWhereCondition(FilterKeyPair... filters) {
        return filters == null || filters.length < 1 ?
                "" :
                " WHERE " + ExoCollection.toArrayString(filters, " AND ");
    }

    /**
     * Получение условия фильтрации по переданным парам ключ-значение.
     * @author Namespace Stedd
     * @param entity сущность таблицы
     * @param fields поля класса
     * @return готовый фильтр
     */
    public static String getWhereCondition(ClassicEntity entity, Field... fields) {
        List<FilterKeyPair> whereList = new ArrayList<>();
        for (Field field : fields) {
            whereList.add(FilterKeyPair.create(field, entity));
        }
        return whereList.isEmpty() ?
                "" :
                " WHERE " + ExoCollection.toListString(whereList, " AND ");
    }

    /**
     * Преобразование SQL-пары ключ-значения в строку.
     * @author Namespace Stedd
     * @return строчное представление SQL-пары ключ-значение
     */
    @Override
    public String toString() {
        // NULL для избежания SQL-Exception
        return (ExoString.notNullStatus(this.key) ? this.key : null) +
                (this.value != null ? " = '" + this.value + "'" : " IS null");
        // TODO: IF this.value == null -> @Default ?
    }

}
