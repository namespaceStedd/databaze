package namespace.stedd.database.crud.buddy;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.data.Field;

import java.util.ArrayList;

/**
 * Приятель по формированию запроса на чтение таблиц.
 * @author Namespace Stedd
 */
public class SelectBuddy extends EveryBuddy {
    private ArrayList<String> fields = new ArrayList<>();   /// Список искомых Полей и их значений
    private ArrayList<Field> parameters = new ArrayList<>();   /// Список Полей и их значений, предназначенных для точной выборки
    private Boolean crosshair;   /// Определение конъюнкции и дизъюнкции данных, Null или False - дизъюнкция, True - конъюнкция
    private Field order;   /// Порядок сортировки данных, где значение: Null при отсутствии порядка сортировки, False при обратной и True при прямой сортировке
    private Integer count;   /// Количество записей в выборке

    /**
     * Создание приятеля запроса на чтение таблицы.
     * @author Namespace Stedd
     * @param database соединение с Базой данных
     * @param table таблица, в которой ищутся данные
     */
    public SelectBuddy(DatabaseManagementSystem database, String table) {
        this.database = database;
        this.table = table;
        if (!this.verifyTableName())
            throw new RuntimeException("Указанной таблицы " + table + " не существует в Базе данных!!!");
    }

    /**
     * Получение названия таблицы для выборки данных.
     * @author Namespace Stedd
     * @return название таблицы
     */
    public String table() {
        return this.table;
    }

    /**
     * Получение искомых Полей таблицы.
     * @author Namespace Stedd
     * @return искомые Поля таблицы
     */
    public ArrayList<String> fields() {
        return this.verifyFieldNames(fields);
    }

    /**
     * Определение искомых Полей таблицы.
     * @author Namespace Stedd
     * @param fields искомые Поля таблицы
     */
    public void defineFields(ArrayList<String> fields) {
        this.fields = verifyFieldNames(fields);
    }

    /**
     * Добавление поля таблицы и его значения к существующим.
     * @author Namespace Stedd
     * @param parameter параметр выборки
     */
    public void addField(String parameter) {
        this.fields.add(parameter);
    }

    /**
     * Получение параметров выборки данных.
     * @author Namespace Stedd
     * @return параметры выборки
     */
    public ArrayList<Field> parameters() {
        return this.verifyFields(parameters);
    }

    /**
     * Определение полей таблицы и их значений.
     * @author Namespace Stedd
     * @param parameters параметры выборки
     */
    public void defineParameters(ArrayList<Field> parameters) {
        this.parameters = verifyFields(parameters);
    }

    /**
     * Добавление поля таблицы и его значения к существующим.
     * @author Namespace Stedd
     * @param parameter параметр выборки
     */
    public void addParameter(Field parameter) {
        this.parameters.add(parameter);
    }

    /**
     * Получение Конъюнкции / дизъюнкции данных.
     * @author Namespace Stedd
     * @return параметры Конъюнкции / дизъюнкции
     */
    public Boolean crosshair() {
        return this.crosshair;
    }

    /**
     * Определение Конъюнкции / дизъюнкции данных.
     * @author Namespace Stedd
     * @param crosshair Конъюнкция / дизъюнкция данных
     */
    public void defineParameters(boolean crosshair) {
        this.crosshair = crosshair;
    }

    /**
     * Получение порядка сортировки данных.
     * @author Namespace Stedd
     * @return порядок сортировки
     */
    public Field order() {
        return this.order;
    }

    /**
     * Определение порядка выборки данных.
     * @author Namespace Stedd
     * @param order порядок выборки
     */
    public void defineOrder(Field order) {
        this.order = order;
    }

    /**
     * Получение количества запрашиваемых данных.
     * @author Namespace Stedd
     * @return количество запрашиваемых данных
     */
    public Integer count() {
        return this.count;
    }

    /**
     * Определение количества нужных данных.
     * @author Namespace Stedd
     * @param count количество данных
     */
    public void defineCount(int count) {
        this.count = count;
    }
}
