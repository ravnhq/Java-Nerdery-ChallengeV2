package weather.dtos;

import java.time.DayOfWeek;
import java.time.Month;
import java.time.OffsetDateTime;
import java.util.Map;

public record WeatherDataDTO(
        String dev_id,
        String name,
        Map<String, String> location,
        Character keep_record,
        OffsetDateTime time,
        Integer year,
        Month month,
        DayOfWeek dayofweek,
        Double airtemp,
        Double atmosphericpressure,
        Double gustspeed,
        Double precipitation,
        Double relativehumidity,
        Double solar,
        Double strikedistance,
        Double strikes,
        Double vapourpressure,
        Double winddirection,
        Double windspeed
) {
}
