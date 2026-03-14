package com.beanhub.setup_service.util;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Objects;

import static com.beanhub.setup_service.constant.UtilityConstant.SYSTEM_TIMEZONE;

public class DateTimeUtil {
    private DateTimeUtil() {
        throw new IllegalStateException("DateTimeUtils class");
    }

    public static OffsetDateTime getCurrentOffsetDateTime() {
        return OffsetDateTime.now()
                .withOffsetSameInstant(ZoneOffset.of(SYSTEM_TIMEZONE));
    }

    public static OffsetDateTime getOffsetDateTime(LocalDateTime localDateTime) {
        if (Objects.isNull(localDateTime)) return null;
        return OffsetDateTime.of(
                localDateTime.getYear(),
                localDateTime.getMonthValue(),
                localDateTime.getDayOfMonth(),
                localDateTime.getHour(),
                localDateTime.getMinute(),
                localDateTime.getSecond(),
                localDateTime.getNano(),
                ZoneOffset.of(SYSTEM_TIMEZONE)
        );
    }
}