package com.rekahdo.library_management_system.utilities;

import java.time.LocalDateTime;

public class GenUtil {

    public static Integer status = 99;
    public static Integer state = 0;

    public static Integer status(){
        return ++status;
    }

    public static Integer state(){
        return --state;
    }

    public static String refNo(int bookId, int userId){
        LocalDateTime date = LocalDateTime.now();
        int year = Integer.parseInt(String.valueOf(date.getYear()).substring(2));
        int month = date.getMonth().getValue();
        int day = date.getDayOfMonth();
        int hour = date.getHour();
        int min = date.getMinute();
        int sec = date.getSecond();

        return "%d%d%d%d%d%dB%dU%d"
                .formatted(year, month, day, hour, min, sec, bookId, userId);
    }

}
