package weather.utils;

import java.lang.reflect.Field;
import java.util.*;

import static weather.utils.ClassTypeUtil.isSpecificTypes;

public class StatisticsUtil {
    public static Map<String, DoubleSummaryStatistics> calculateDoubleSummaryStatisticsOfObjectAttributes(List<?> records) {
        Map<String, DoubleSummaryStatistics> summaryStatistics = new HashMap<>();

        if (records == null || records.isEmpty()) {
            return summaryStatistics;
        }

        var fieldList = Arrays.stream(records.getFirst().getClass().getDeclaredFields())
                .filter(f -> isSpecificTypes(f.getType(), Double.class))
                .toList();

        for (Field field : fieldList) {
            DoubleSummaryStatistics doubleSummaryStatistics = records.stream()
                    .map(record -> {
                        try {
                            field.setAccessible(true);
                            return field.get(record);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .filter(Objects::nonNull)
                    .mapToDouble(el -> Double.parseDouble(el.toString()))
                    .summaryStatistics();

            summaryStatistics.put(field.getName(), doubleSummaryStatistics);
        }

        return summaryStatistics;
    }
}
