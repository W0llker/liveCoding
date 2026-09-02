package liveCoding.dataTime;

import java.time.*;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;

public class DataTimeTest {
    static void main() {
        LocalDate now = LocalDate.of(1999, Month.APRIL, 1);
        System.out.println(now.getYear());
        System.out.println(now.getDayOfWeek());
        System.out.println(now.getDayOfMonth());
        System.out.println(now.getDayOfYear());
        System.out.println(now.isLeapYear());
        now.get(ChronoField.DAY_OF_MONTH);
        now.get(ChronoField.DAY_OF_MONTH);


        System.out.println("******************************");
        LocalTime time = LocalTime.of(13, 45, 20);
        System.out.println(time.getHour());
        System.out.println(time.getMinute());
        System.out.println(time.getSecond());

        System.out.println("******************************");

        LocalDateTime timeLocal = LocalDateTime.of(1999, Month.APRIL, 1, 1, 1, 1);
        LocalDateTime timeTest = LocalDateTime.of(now, time);
        LocalDateTime timeTest2 = now.atTime(13, 45, 20);
        LocalDateTime timeTest3 = now.atTime(time);
        System.out.println("****************************************************");
        System.out.println(ZoneId.getAvailableZoneIds());
        System.out.println("****************************************************");
        System.out.println(LocalDateTime.now(ZoneId.of("America/Los_Angeles")));

    }
}
