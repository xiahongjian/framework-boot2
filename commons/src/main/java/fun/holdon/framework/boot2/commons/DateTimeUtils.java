package fun.holdon.framework.boot2.commons;

import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;

/**
 * 事件日期相关操作的工具类。
 * 使用方法应该是创建一个bean，让spring管理，使用的时候注入对象，构造函数的Clock对象
 * 也应该由spring管理，这样在测试的时候只要创建特定的Clock就能实现当前时间的控制。
 */
@RequiredArgsConstructor
public class DateTimeUtils {
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String SHORT_DATE_FORMAT = "yyyyMMdd";
    public static final String SHORT_DATE_TIME_FORMAT = "yyyyMMddHHmmss";
    private final Clock clock;

    public LocalDateTime now() {
        return LocalDateTime.now(clock);
    }

    public long nowTimestamp() {
        return now().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public String nowStr(String format) {
        return now().format(DateTimeFormatter.ofPattern(format));
    }

    public String nowStr() {
        return nowStr(DATE_TIME_FORMAT);
    }

    public LocalDateTime after(long amount, TemporalUnit unit) {
        return now().plus(amount, unit);
    }

    public LocalDateTime after(long amountOfSends) {
        return after(amountOfSends, ChronoUnit.SECONDS);
    }

    public long timestampAfter(long amount, TemporalUnit unit) {
        return after(amount, unit).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public long timestampAfter(long amountOfSeconds) {
        return timestampAfter(amountOfSeconds, ChronoUnit.SECONDS);
    }

    public LocalDateTime before(long amount, TemporalUnit unit) {
        return now().minus(amount, unit);
    }

    public LocalDateTime before(long amountOfSeconds) {
        return before(amountOfSeconds, ChronoUnit.SECONDS);
    }
}
