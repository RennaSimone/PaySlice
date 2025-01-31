package com.example.payslice.util;

import androidx.room.TypeConverter;
import java.util.Date;

public class DateTypeConverter {

    // Converte Date in Long (timestamp)
    @TypeConverter
    public static Long fromDate(Date date) {
        return date != null ? date.getTime() : null;
    }

    // Converte Long (timestamp) in Date
    @TypeConverter
    public static Date toDate(Long timestamp) {
        return timestamp != null ? new Date(timestamp) : null;
    }
}

