package weather.entities;

import java.util.regex.Pattern;

public enum Month {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;

    public static String getShortName(Month month) {
        return Pattern.compile("^.").matcher(month.name()).replaceFirst(m -> m.group().toUpperCase()).substring(0, 3);
    }
}
