package weather.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.DayOfWeek;
import java.time.Month;

public class ObjectMapperUtil {
    // Get an instance of object mapper with all modules
    // registered (JavaTime, MonthModule and DayOfWeekModule)
    public static ObjectMapper createObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();

        SimpleModule moduleMonth = new SimpleModule();
        moduleMonth.addDeserializer(Month.class, new MonthDeserializer());

        SimpleModule moduleDayOfWeek = new SimpleModule();
        moduleDayOfWeek.addDeserializer(DayOfWeek.class, new DayOfWeekDeserializer());

        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.registerModule(moduleMonth);
        objectMapper.registerModule(moduleDayOfWeek);

        return objectMapper;
    }
}
