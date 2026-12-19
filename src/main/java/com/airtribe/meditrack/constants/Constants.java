package com.airtribe.meditrack.constants;
import java.nio.file.Path;
public final class Constants {
    private Constants() {}
    public static final double TAX_RATE = 0.18;
    public static final Path DATA_DIR = Path.of("data");
    public static final int APPOINTMENT_DURATION_MINUTES = 30;
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm";
}
