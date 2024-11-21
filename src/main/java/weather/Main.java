package weather;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import weather.dtos.WeatherDataDTO;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static weather.utils.ObjectMapperUtil.createObjectMapper;
import static weather.utils.StatisticsUtil.calculateDoubleSummaryStatisticsOfObjectAttributes;
import static weather.utils.StringUtil.toUpperCamelCase;

public class Main {

    /**
     * Your task is to download the file and make a script in Java that
     * reads it, parses it,and returns some statistical data about the file:
     * <p>
     * 1. The average, minimum ,and maximum of each metric in total
     * (i.e. consider the totality of records) The output should look like:
     * <p>
     * - Air temperature: 12.34
     * - Atmospheric pressure: 12.34
     * - …
     * <p>
     * 2. The average, minimum, and maximum of each metric, per day contained
     * in the file. The output should look like:
     * <p>
     * Saturday 2021-11-13:
     * - Air temperature: 12.34
     * - Atmospheric pressure: 12.34
     * - …
     */

    public static void main(String[] args) {
        ObjectMapper objectMapper = createObjectMapper();
        TypeReference<List<WeatherDataDTO>> typeReferenceListWeatherDataDTO = new TypeReference<>() {
        };

        List<WeatherDataDTO> listWeatherDataDTO;

        Path path = Path.of("weather-stations-city-of-geelong.json");

        try {
            listWeatherDataDTO = objectMapper.readValue(
                    path.toFile(),
                    typeReferenceListWeatherDataDTO
            );

            // statistics of all records
            statisticsOfRecords(listWeatherDataDTO);

            // statistics of records per day
            statisticsOfRecordsPerDay(listWeatherDataDTO);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void statisticsOfRecords(List<WeatherDataDTO> records) {
        Map<String, DoubleSummaryStatistics> generalResults = calculateDoubleSummaryStatisticsOfObjectAttributes(records);
        generalResults.forEach((k, v) -> {
            System.out.printf("\n%s%n \tAverage: %.2f%n \tMinimum: %.2f%n \tMaximum: %.2f%n",
                    toUpperCamelCase(k), v.getAverage(), v.getMin(), v.getMax()
            );
        });
    }

    public static void statisticsOfRecordsPerDay(List<WeatherDataDTO> records) {
        var streamMapGroupedByDay = records.stream()
                .collect(Collectors.groupingBy(
                        o -> o.time().toLocalDate()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ))
                .entrySet().stream()
                .map(el -> {
                    Map<String, DoubleSummaryStatistics> summaryStatistics = calculateDoubleSummaryStatisticsOfObjectAttributes(el.getValue());

                    Map<LocalDate, Map<String, DoubleSummaryStatistics>> result = new HashMap<>();

                    result.put(el.getKey(), summaryStatistics);

                    return result;
                });

        streamMapGroupedByDay.forEach((k) ->
                k.forEach((l, v) -> {
                    System.out.println("\n" + toUpperCamelCase(l.getDayOfWeek()) + " " + DateTimeFormatter.ofPattern("yyyy-MM-dd").format(l));
                    v.forEach((o, p) -> {

                        System.out.printf("%s%n \tAverage: %.2f%n \tMinimum: %.2f%n \tMaximum: %.2f%n",
                                toUpperCamelCase(o), p.getAverage(), p.getMin(), p.getMax()
                        );
                    });
                }));
    }
}
