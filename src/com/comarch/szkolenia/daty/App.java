package com.comarch.szkolenia.daty;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class App {
    public static void main(String[] args) {
        Date date = new Date();

        System.out.println(date);

        LocalTime localTime = LocalTime.now();
        System.out.println(localTime);
        LocalTime myLocalTime = LocalTime.of(15, 35, 50, 3245);
        System.out.println(myLocalTime);

        LocalDate localDate = LocalDate.now();
        System.out.println(localDate);
        LocalDate myLocalDate = LocalDate.of(2023, 1, 20);
        System.out.println(myLocalDate);

        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);
        LocalDateTime myLocalDateTime = LocalDateTime.of(2024, 7, 14, 15, 33, 50);
        System.out.println(myLocalDateTime);
        LocalDateTime myLocalDateTime2 = LocalDateTime.of(
                LocalDate.of(2020, 10, 15),
                LocalTime.of(15, 30, 50)
        );
        System.out.println(myLocalDateTime2);

        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        System.out.println(zonedDateTime);
        ZonedDateTime myZonedDateTime = ZonedDateTime.of(
                LocalDate.of(2012, 12, 15),
                LocalTime.of(14, 44, 58),
                ZoneId.of("America/Phoenix")
        );
        System.out.println(myZonedDateTime);

        Instant instant = zonedDateTime.toInstant();
        ZonedDateTime.ofInstant(instant, ZoneId.of("Europe/Warsaw"));

        Instant instant1 = Instant.now();
        Instant instant2 = myZonedDateTime.toInstant();

        Duration duration = Duration.between(instant1, instant2);
        System.out.println(duration);

        System.out.println(myLocalDateTime2);
        System.out.println(myLocalDateTime2.minusMinutes(40));

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd : HH:mm:ss");

        System.out.println(myLocalDateTime2.format(dateTimeFormatter));

        String dateString = "2024-06-14 : 13:12:44";
        LocalDateTime localDateTime1 = LocalDateTime.parse(dateString, dateTimeFormatter);

        System.out.println(localDateTime1);
    }
}
