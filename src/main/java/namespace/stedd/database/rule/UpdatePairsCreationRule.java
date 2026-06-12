package namespace.stedd.database.rule;

import namespace.stedd.data.reflection.AnnotationSplitter;
import namespace.stedd.data.type.KeyPair;
import namespace.stedd.database.ClassicEntity;

import java.lang.reflect.Field;

/**
 * Правило преобразования поля в строку обновляющей пары "ключ-значение".
 * @author Namespace Stedd
 */
@Deprecated(since = "2.1", forRemoval = true)
public class UpdatePairsCreationRule implements AnnotationSplitter.FieldRule {

    private final ClassicEntity entity;   // Классическая сущность таблицы

    /**
     * Создание правила преобразования поля в строку обновляющей пары "ключ-значение".
     * @author Namespace Stedd
     * @param entity классическая сущность таблицы
     */
    public UpdatePairsCreationRule(ClassicEntity entity) {
        this.entity = entity;
    }

    /**
     * Создание правила преобразования поля в строку обновляющей пары "ключ-значение".
     * @author Namespace Stedd
     * @param entity классическая сущность таблицы
     * @return правило преобразования поля в строку обновляющей пары "ключ-значение"
     */
    public static UpdatePairsCreationRule create(ClassicEntity entity) {
        return new UpdatePairsCreationRule(entity);
    }

    /**
     * Преобразование поля в строку обновляющей пары "ключ-значение".
     * @author Namespace Stedd
     * @param field поле класса
     * @return пара "ключ-значение"
     */
    @Override
    public String toString(Field field) {
        try {
            return this.getUpdatePair(field);
        }
        catch (IllegalAccessException ignored) {
            return "";
        }
    }

    /**
     * Получение пары ключ-значения запроса по обновлению данных.
     * @author Namespace Stedd
     * @param field поле с записанными данными
     * @return пара ключ-значения
     * @throws IllegalAccessException исключение недоступности поля
     */
    public String getUpdatePair(Field field) throws IllegalAccessException {
        field.setAccessible(true);
        String name = field.getName();
        Object value = field.get(this.entity);
        return name + " = " + (value != null ? "'" + value + "'" : "null");
    }

    /**
     * Получение пары ключ-значения запроса по обновлению данных.
     * @author Namespace Stedd
     * @param column название столбца
     * @param value значение столбца
     * @return пара ключ-значения
     */
    public static String getUpdatePair(String column, Object value) {
        return column + " = " + (value != null ? "'" + value + "'" : "null");
    }

    /**
     * Получение пары ключ-значения запроса по обновлению данных.
     * @author Namespace Stedd
     * @param keyPair пара ключ-значение
     * @return пара ключ-значения
     */
    public static String getUpdatePair(KeyPair keyPair) {
        return getUpdatePair(keyPair.getKey(), keyPair.getValue());
    }

}
