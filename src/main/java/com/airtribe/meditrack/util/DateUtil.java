package com.airtribe.meditrack.util;
import com.airtribe.meditrack.constants.Constants; import java.time.LocalDateTime; import java.time.format.DateTimeFormatter; import java.time.format.DateTimeParseException;
public final class DateUtil {
    private static final DateTimeFormatter FORMATTER=DateTimeFormatter.ofPattern(Constants.DATE_TIME_PATTERN);
    private DateUtil() {}
    public static LocalDateTime parseDateTime(String value){try{return LocalDateTime.parse(value,FORMATTER);}catch(DateTimeParseException e){throw new IllegalArgumentException("Use yyyy-MM-dd HH:mm format");}}
}
