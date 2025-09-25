package uz.pdp.util;

import java.time.Duration;

public class DateUtil {
    public static String formatDuration(Duration duration) {
        return duration.toSeconds() + " sec";
    }
}
