package weather.entities;

import java.util.regex.Pattern;

public enum DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static String getUpperCamelCaseName(DayOfWeek day) {
        return Pattern.compile("^.").matcher(day.name()).replaceFirst(m -> m.group().toUpperCase());
    }
}
