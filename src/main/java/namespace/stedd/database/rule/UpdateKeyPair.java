package namespace.stedd.database.rule;

import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.data.type.ExoString;
import namespace.stedd.data.type.KeyPair;
import namespace.stedd.database.ClassicEntity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Пара ключ-значения для SQL-запросов по обновлению данных.
 * @author Namespace Stedd
 */
public class UpdateKeyPair extends KeyPair {

    /**
     * Создание обновляющей пары ключ-значение.
     * @author Namespace Stedd
     * @param key ключ
     * @param value значение
     */
    public UpdateKeyPair(String key, Object value) {
        super(key, value);
    }

    /**
     * Создание обновляющей пары ключ-значение по полю и экземпляру класса, хранящему это значение.
     * @author Namespace Stedd
     * @param field поле класса
     * @param instance экземпляр класса
     */
    public UpdateKeyPair(Field field, Object instance) {
        super(field, instance);
    }

    /**
     * Создание обновляющей пары ключ-значение.
     * @author Namespace Stedd
     * @param key ключ
     * @param value значение
     * @return пара ключ-значение по фильтрации данных
     */
    public static UpdateKeyPair create(String key, Object value) {
        return new UpdateKeyPair(key, value);
    }

    /**
     * Создание обновляющей пары ключ-значение по полю и экземпляру класса, хранящему это значение.
     * @author Namespace Stedd
     * @param field поле класса
     * @param instance экземпляр класса
     * @return пара ключ-значение по фильтрации данных
     */
    public static UpdateKeyPair create(Field field, Object instance) {
        return new UpdateKeyPair(field, instance);
    }

    /**
     * Получение условия обновления по переданным парам ключ-значение.
     * @author Namespace Stedd
     * @param updates перечисление условий обновления
     * @return готовая структура обновления
     */
    public static String getSetCondition(UpdateKeyPair... updates) {
        List<String> setList = new ArrayList<>();
        for (UpdateKeyPair update : updates) {
            String setterString = update.toString();
            if (ExoString.notNullStatus(setterString)) {
                setList.add(setterString);
            }
        }
        return setList.isEmpty() ?
                "" :
                " SET " + ExoString.toListString(setList, ", ");
    }

    /**
     * Получение условия обновления по переданным парам ключ-значение.
     * @author Namespace Stedd
     * @param entity сущность таблицы
     * @param fields поля класса
     * @return готовая структура обновления
     */
    public static String getSetCondition(ClassicEntity entity, Field... fields) {
        List<UpdateKeyPair> setList = new ArrayList<>();
        for (int i = 0; fields != null && fields.length > i; i++) {
            Field field = fields[i];
            UpdateKeyPair keyPair = UpdateKeyPair.create(field, entity);
            if (ExoString.notNullStatus(keyPair.toString())) {
                setList.add(keyPair);
            }
        }
        return setList.isEmpty() ?
                "" :
                " SET " + ExoCollection.toListString(setList, ", ");
    }

    /**
     * Преобразование SQL-пары ключ-значения в строку.
     * @author Namespace Stedd
     * @return строчное представление SQL-пары ключ-значение
     */
    @Override
    public String toString() {
        // TODO: In One Time (/./)
        return (ExoString.notNullStatus(this.key)) ?
                this.key + " = " + (this.value != null ? "'" + this.value + "'" : "null") :
                "";
    }

}
