package weather.utils;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ClassTypeUtil {
    public static boolean isSpecificTypes(Class<?> classToEvaluate, Class<?>... classes) {
        if (classes == null || classes.length == 0) {
            return false;
        } else {
            return Stream.of(classes).collect(Collectors.toSet()).contains(classToEvaluate);
        }
    }

    public static final Set<Class<?>> primitiveTypes = Stream.of(
            byte.class, short.class, int.class, long.class,
            float.class, double.class
    ).collect(Collectors.toSet());

    public static boolean isNumericType(Class<?> cls) {
        if (cls.isPrimitive()) {
            return primitiveTypes.contains(cls);
        } else {
            return Number.class.isAssignableFrom(cls);
        }
    }

    public static boolean isReflectedAsNumber(Class<?> type) {
        return isNumericType(type);
    }
}
