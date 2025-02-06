package namespace.stedd.database.crud.component;

/**
 * Тип запросов в Базу данных.
 * @author Namespace Stedd
 */
public enum Type {
    SELECT,   /// Запрос данных из таблицы (READ)
    INSERT,   /// Запись данных в таблицу (CREATE)
    UPDATE,   /// Обновление данных в таблице (UPDATE)
    DELETE,   /// Удаление данных из таблицы
    DEFAULT   /// Неопределённый запрос
}
