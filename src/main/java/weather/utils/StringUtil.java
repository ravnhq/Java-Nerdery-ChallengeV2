package weather.utils;

import java.util.regex.Pattern;

public class StringUtil {

    // returns a String with the first character in capital
    public static <T> String toUpperCamelCase(T element) {
        return Pattern.compile("^.").matcher(element.toString().toLowerCase()).replaceFirst(m -> m.group().toUpperCase());
    }
}
