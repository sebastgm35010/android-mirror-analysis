package com.google.android.material.datepicker;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
class DateStrings {
    private DateStrings() {
    }

    static Pair<String, String> getDateRangeString(@Nullable Long l6, @Nullable Long l7) {
        return getDateRangeString(l6, l7, null);
    }

    static String getDateString(long j7) {
        return getDateString(j7, null);
    }

    static String getMonthDay(long j7) {
        return getMonthDay(j7, Locale.getDefault());
    }

    static String getMonthDayOfWeekDay(long j7) {
        return getMonthDayOfWeekDay(j7, Locale.getDefault());
    }

    static String getYearMonth(Context context, long j7) {
        return DateUtils.formatDateTime(context, j7 - ((long) TimeZone.getDefault().getOffset(j7)), 36);
    }

    static String getYearMonthDay(long j7) {
        return getYearMonthDay(j7, Locale.getDefault());
    }

    static String getYearMonthDayOfWeekDay(long j7) {
        return getYearMonthDayOfWeekDay(j7, Locale.getDefault());
    }

    static Pair<String, String> getDateRangeString(@Nullable Long l6, @Nullable Long l7, @Nullable SimpleDateFormat simpleDateFormat) {
        if (l6 == null && l7 == null) {
            return Pair.create(null, null);
        }
        if (l6 == null) {
            return Pair.create(null, getDateString(l7.longValue(), simpleDateFormat));
        }
        if (l7 == null) {
            return Pair.create(getDateString(l6.longValue(), simpleDateFormat), null);
        }
        Calendar todayCalendar = UtcDates.getTodayCalendar();
        Calendar utcCalendar = UtcDates.getUtcCalendar();
        utcCalendar.setTimeInMillis(l6.longValue());
        Calendar utcCalendar2 = UtcDates.getUtcCalendar();
        utcCalendar2.setTimeInMillis(l7.longValue());
        if (simpleDateFormat != null) {
            return Pair.create(simpleDateFormat.format(new Date(l6.longValue())), simpleDateFormat.format(new Date(l7.longValue())));
        }
        if (utcCalendar.get(1) == utcCalendar2.get(1)) {
            return utcCalendar.get(1) == todayCalendar.get(1) ? Pair.create(getMonthDay(l6.longValue(), Locale.getDefault()), getMonthDay(l7.longValue(), Locale.getDefault())) : Pair.create(getMonthDay(l6.longValue(), Locale.getDefault()), getYearMonthDay(l7.longValue(), Locale.getDefault()));
        }
        return Pair.create(getYearMonthDay(l6.longValue(), Locale.getDefault()), getYearMonthDay(l7.longValue(), Locale.getDefault()));
    }

    static String getDateString(long j7, @Nullable SimpleDateFormat simpleDateFormat) {
        Calendar todayCalendar = UtcDates.getTodayCalendar();
        Calendar utcCalendar = UtcDates.getUtcCalendar();
        utcCalendar.setTimeInMillis(j7);
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j7));
        }
        return todayCalendar.get(1) == utcCalendar.get(1) ? getMonthDay(j7) : getYearMonthDay(j7);
    }

    static String getMonthDay(long j7, Locale locale) {
        return UtcDates.getAbbrMonthDayFormat(locale).format(new Date(j7));
    }

    static String getMonthDayOfWeekDay(long j7, Locale locale) {
        return UtcDates.getAbbrMonthWeekdayDayFormat(locale).format(new Date(j7));
    }

    static String getYearMonthDay(long j7, Locale locale) {
        return UtcDates.getYearAbbrMonthDayFormat(locale).format(new Date(j7));
    }

    static String getYearMonthDayOfWeekDay(long j7, Locale locale) {
        return UtcDates.getYearAbbrMonthWeekdayDayFormat(locale).format(new Date(j7));
    }
}
