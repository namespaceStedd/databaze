package namespace.stedd.database.adapter;

import namespace.stedd.data.adapter.LocalDateTimeAdapter;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

/**
 * Специализированный адаптер формата Даты и Времени.
 * @author Namespace Stedd
 */
public class TimeStampAdapter extends LocalDateTimeAdapter {

    /**
     * Строчный формат Даты и Времени для TIMESTAMP-полей.
     */
    public static final String format = "yyyy-MM-dd HH:mm:ss";

    /**
     * Формат Даты и Времени, используемый для преобразования Временных данных из TIMESTAMP.
     */
    public static final DateTimeFormatter formatter = new DateTimeFormatterBuilder()
            .appendPattern(format)
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            // .appendOffset("+HH:mm", "+00:00")
            .toFormatter();

    /**
     * Создание специализированного адаптера формата Даты и Времени.
     * @author Namespace Stedd
     */
    public TimeStampAdapter() {
        super(formatter);
    }

    /**
     * Создание специализированного адаптера формата Даты и Времени.
     * @author Namespace Stedd
     * @return специализированный адаптер формата Даты и Времени
     */
    public static TimeStampAdapter create() {
        return new TimeStampAdapter();
    }

}
